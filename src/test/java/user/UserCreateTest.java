package user;

import data.TestData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.UserCreate;
import org.junit.After;
import org.junit.Test;
import steps.UserSteps;
import utils.BaseTest;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class UserCreateTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();
    private String accessToken;

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Создание уникального пользователя: 200")
    public void createUniqueUserTest() {
        UserCreate user = TestData.getRandomUser();
        Response response = userSteps.createUser(user);
        accessToken = response.body().path("accessToken");
        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Создание уже существующего пользователя: 403 и message")
    public void createExistingUserTest() {
        UserCreate user = TestData.getRandomUser();
        Response firstResponse = userSteps.createUser(user);
        accessToken = firstResponse.body().path("accessToken");
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без email: 403 и message")
    public void createUserWithoutEmailTest() {
        UserCreate user = TestData.getUserWithoutEmail();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без password: 403 и message")
    public void createUserWithoutPasswordTest() {
        UserCreate user = TestData.getUserWithoutPassword();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без name: 403 и message")
    public void createUserWithoutNameTest() {
        UserCreate user = TestData.getUserWithoutName();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
