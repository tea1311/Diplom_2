package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.UserCreate;
import models.UserLogin;

import static constants.Urls.*;
import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Создание пользователя")
    public Response createUser (UserCreate user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(USER_REGISTER);
    }

    @Step("Авторизация пользователя")
    public Response loginUser (UserLogin user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(USER_LOGIN);
    }

    @Step("Удаление пользователя по токену")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(USER_DELETE);
    }
}
