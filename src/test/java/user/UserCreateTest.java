package user;

import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.UserCreate;
import org.junit.After;
import org.junit.Test;
import steps.UserSteps;
import utils.BaseTest;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.apache.http.HttpStatus.SC_OK;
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
    @DisplayName("Создание уникального пользователя")
    @Description("Проверка успешного создания нового уникального пользователя")
    public void createUniqueUserTest() {
        UserCreate user = TestData.getRandomUser();
        Response response = userSteps.createUser(user);
        accessToken = response.body().path("accessToken");
        response.then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Создание уже существующего пользователя")
    @Description("Проверка, что нельзя создать пользователя, который уже существует")
    public void createExistingUserTest() {
        UserCreate user = TestData.getRandomUser();
        Response firstResponse = userSteps.createUser(user);
        accessToken = firstResponse.body().path("accessToken");
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без email")
    @Description("Проверка ошибки при создании пользователя без email")
    public void createUserWithoutEmailTest() {
        UserCreate user = TestData.getUserWithoutEmail();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без password")
    @Description("Проверка ошибки при создании пользователя без password")
    public void createUserWithoutPasswordTest() {
        UserCreate user = TestData.getUserWithoutPassword();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без name")
    @Description("Проверка ошибки при создании пользователя без name")
    public void createUserWithoutNameTest() {
        UserCreate user = TestData.getUserWithoutName();
        Response response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
