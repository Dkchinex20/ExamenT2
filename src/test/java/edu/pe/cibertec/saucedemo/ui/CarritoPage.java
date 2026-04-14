package edu.pe.cibertec.saucedemo.ui;

import net.serenitybdd.core.annotations.findby.By;

public class CarritoPage {

    public static final String CART_BADGE = "[data-test='shopping-cart-badge']";
    public static final String CART_LINK = "[data-test='shopping-cart-link']";
    public static final String INVENTORY_ITEM_NAME = "[data-test='inventory-item-name']";

    public static String removeButtonFor(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        return "[data-test='remove-" + id + "']";
    }

    public static String addToCartButtonFor(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        return "[data-test='add-to-cart-" + id + "']";
    }
}