package com.nextuple.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By items = By.className("cart_item");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) { super(driver); }

    public int getItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(items));
        return driver.findElements(items).size();
    }

    public CheckoutPage checkout() {
        click(checkoutBtn);
        return new CheckoutPage(driver);
    }
}
