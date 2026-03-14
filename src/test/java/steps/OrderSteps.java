package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.OrderCreate;

import static constants.Urls.ORDER_CREATE;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создание заказа с авторизацией")
    public Response createOrderWithAuth(OrderCreate order, String accessToken) {
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .body(order)
                .when()
                .post(ORDER_CREATE);
    }

    @Step("Создание заказа без авторизации")
    public Response createOrderWithoutAuth(OrderCreate order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(ORDER_CREATE);
    }
}
