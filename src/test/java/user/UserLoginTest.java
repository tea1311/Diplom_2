package user;

import data.TestData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.UserCreate;
import models.UserLogin;
import org.junit.After;
import org.junit.Test;
import steps.UserSteps;
import utils.BaseTest;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class UserLoginTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();
    private String accessToken;

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Логин существующего пользователя: 200")
    public void loginExistingUserTest() {
        UserCreate user = TestData.getRandomUser();
        Response createResponse = userSteps.createUser(user);
        accessToken = createResponse.body().path("accessToken");

        UserLogin loginData = TestData.getLoginData(user);

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Логин с неверным email: 401 и message")
    public void loginWithWrongEmailTest() {

        UserCreate user = TestData.getRandomUser();
        Response createResponse = userSteps.createUser(user);
        accessToken = createResponse.body().path("accessToken");

        UserLogin loginData = TestData.getLoginWithWrongEmail();

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Логин с неверным password: 401 и message")
    public void loginWithWrongPasswordTest() {

        UserCreate user = TestData.getRandomUser();
        Response createResponse = userSteps.createUser(user);
        accessToken = createResponse.body().path("accessToken");

        UserLogin loginData = TestData.getLoginWithWrongPassword(user);

        Response response = userSteps.loginUser(loginData);

        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
