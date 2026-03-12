package models;

import java.util.List;

public class OrderCreate {
    private List<String> ingredients;

    public OrderCreate(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public List<String> getIngredients() {
        return ingredients;
    }
}
