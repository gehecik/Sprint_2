package org.example;

import model.Food;
import model.Meat;
import model.Apple;
import model.constants.Colour;
import model.service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        var meat = new Meat(5, 100);
        var redApple = new Apple(10, 50, Colour.COLOUR_RED);
        var greenApple = new Apple(8, 60, Colour.COLOUR_GREEN);
        Food[] el = {meat, redApple, greenApple};
        var cart = new ShoppingCart(el);

        System.out.printf("Общая сумма товаров без скидки: %.1f\n", cart.getTotalPrice());
        System.out.printf("Общая сумма товаров со скидкой: %.1f\n", cart.getTotalPriceWithDiscount());
        System.out.printf("Сумма всех вегетарианских продуктов без скидки: %.1f\n", cart.getTotalPriceVegetarian());
    }
}