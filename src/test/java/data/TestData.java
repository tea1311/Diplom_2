package data;

import models.OrderCreate;
import models.UserCreate;
import models.UserLogin;

import java.util.List;
import java.util.UUID;

public class TestData {

    public static final String FIRST_INGREDIENT = "61c0c5a71d1f82001bdaaa6d";
    public static final String SECOND_INGREDIENT = "61c0c5a71d1f82001bdaaa6f";
    public static final String WRONG_INGREDIENT = "invalidHash";

    public static UserCreate getRandomUser() {
        String randomPart = UUID.randomUUID().toString().substring(0,6);
        String email = "test" + randomPart + "@yandex.ru";
        String password = "pass" + randomPart + "123";
        String name = "user" + randomPart;
        return new UserCreate(email, password, name);
    }

    public static UserCreate getUserWithoutEmail() {
        UserCreate user = getRandomUser();
        return new UserCreate(null, user.getPassword(), user.getName());
    }

    public static UserCreate getUserWithoutPassword() {
        UserCreate user = getRandomUser();
        return new UserCreate(user.getEmail(), null, user.getName());
    }

    public static UserCreate getUserWithoutName() {
        UserCreate user = getRandomUser();
        return new UserCreate(user.getEmail(), user.getPassword(), null);
    }

    public static UserLogin getLoginData(UserCreate user) {
        return new UserLogin(user.getEmail(), user.getPassword());
    }

    public static UserLogin getLoginWithWrongEmail() {
        String randomPart = UUID.randomUUID().toString().substring(0, 6);
        return new UserLogin("wrong" + randomPart + "@yandex.ru", "password123");
    }

    public static UserLogin getLoginWithWrongPassword(UserCreate user) {
        return new UserLogin(user.getEmail(), "wrongPassword123");
    }

    public static OrderCreate getOrderWithIngredients() {
        return new OrderCreate(List.of(FIRST_INGREDIENT, SECOND_INGREDIENT));
    }

    public static OrderCreate getOrderWithoutIngredients() {
        return new OrderCreate(List.of());
    }

    public static OrderCreate getOrderWithWrongIngredientHash() {
        return new OrderCreate(List.of(WRONG_INGREDIENT));
    }
}
