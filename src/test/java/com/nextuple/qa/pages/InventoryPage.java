package com.nextuple.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private final By title = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) { super(driver); }

    public String getTitle() { return text(title); }

    // slug example: "sauce-labs-backpack"
    public InventoryPage addToCart(String slug) {
        click(By.id("add-to-cart-" + slug));
        return this;
    }

    public String getCartCount() { return text(cartBadge); }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }
}
