package model.service;

import model.Food;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ShoppingCart {
    private Food[] shoppingCart;

    public ShoppingCart(Food[] shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public double getTotalPrice(){

        return Arrays.stream(shoppingCart).
                mapToDouble(Food::totalPrice)
                .sum();
    }

    public double getTotalPriceWithDiscount() {
        return Arrays.stream(shoppingCart).
                mapToDouble(Food::totalPriceWithDiscount)
                .sum();
    }

    public double getTotalPriceVegetarian() {
        return IntStream.range(0, shoppingCart.length)
                .filter(i -> shoppingCart[i].getIsVegetarian())
                .mapToDouble(i -> shoppingCart[i].totalPrice())
                .sum();
    }
}
