package user;

import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.UserCreate;
import models.UserLogin;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;
import utils.BaseTest;

import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class UserLoginTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();
    private String accessToken;
    private UserCreate user;

    @Before
    public void setUpUser() {
        user = TestData.getRandomUser();
        Response createResponse = userSteps.createUser(user);
        accessToken = createResponse.body().path("accessToken");
    }

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Логин существующего пользователя")
    @Description("Проверка успешной авторизации ранее созданного пользователя")
    public void loginExistingUserTest() {
        UserLogin loginData = TestData.getLoginData(user);

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Логин с неверным email")
    @Description("Проверка ошибки авторизации при вводе неверного email")
    public void loginWithWrongEmailTest() {

        UserLogin loginData = TestData.getLoginWithWrongEmail();

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Логин с неверным password")
    @Description("Проверка ошибки авторизации при вводе неверного пароля")
    public void loginWithWrongPasswordTest() {

        UserLogin loginData = TestData.getLoginWithWrongPassword(user);

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
