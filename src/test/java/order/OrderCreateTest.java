package order;

import data.TestData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.OrderCreate;
import models.UserCreate;
import org.junit.After;
import org.junit.Test;
import steps.OrderSteps;
import steps.UserSteps;
import utils.BaseTest;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderCreateTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();
    private final OrderSteps orderSteps = new OrderSteps();

    private String accessToken;

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Создание заказа с авторизацией")
    public void createOrderWithAuthTest() {

        UserCreate user = TestData.getRandomUser();
        Response createUserResponse = userSteps.createUser(user);

        accessToken = createUserResponse.body().path("accessToken");

        OrderCreate order = TestData.getOrderWithIngredients();

        Response response = orderSteps.createOrderWithAuth(order, accessToken);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    public void createOrderWithoutAuthTest() {

        OrderCreate order = TestData.getOrderWithIngredients();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    public void createOrderWithoutIngredientsTest() {

        OrderCreate order = TestData.getOrderWithoutIngredients();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиентов (ожидаем 500 по документации)")
    public void createOrderWithWrongIngredientHashTest() {

        OrderCreate order = TestData.getOrderWithWrongIngredientHash();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(500);
    }
}