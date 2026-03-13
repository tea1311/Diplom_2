package order;

import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.OrderCreate;
import models.UserCreate;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.OrderSteps;
import steps.UserSteps;
import utils.BaseTest;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderCreateTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();
    private final OrderSteps orderSteps = new OrderSteps();

    private String accessToken;
    private UserCreate user;

    @Before
    public void setUpUser() {
        user = TestData.getRandomUser();
        Response createUserResponse = userSteps.createUser(user);
        accessToken = createUserResponse.body().path("accessToken");
    }

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Создание заказа с авторизацией")
    @Description("Проверка успешного создания заказа авторизованным пользователем")
    public void createOrderWithAuthTest() {

        OrderCreate order = TestData.getOrderWithIngredients();

        Response response = orderSteps.createOrderWithAuth(order, accessToken);

        response.then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    @Description("Проверка успешного создания заказа без авторизации")
    public void createOrderWithoutAuthTest() {

        OrderCreate order = TestData.getOrderWithIngredients();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    @Description("Проверка ошибки при создании заказа без списка ингредиентов")
    public void createOrderWithoutIngredientsTest() {

        OrderCreate order = TestData.getOrderWithoutIngredients();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(SC_BAD_REQUEST)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиентов")
    @Description("Проверка ответа сервера при создании заказа с некорректным хешем ингредиента")
    public void createOrderWithWrongIngredientHashTest() {

        OrderCreate order = TestData.getOrderWithWrongIngredientHash();

        Response response = orderSteps.createOrderWithoutAuth(order);

        response.then()
                .statusCode(SC_INTERNAL_SERVER_ERROR);
    }
}