package com.nextuple.qa.tests;

import com.nextuple.qa.pages.CartPage;
import com.nextuple.qa.pages.CheckoutPage;
import com.nextuple.qa.pages.InventoryPage;
import com.nextuple.qa.pages.LoginPage;
import com.nextuple.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutUiTest extends BaseTest {

    @Test(groups = "ui", description = "TC_UI_04 end-to-end purchase of 2 items")
    public void endToEndOrder() {
        InventoryPage inventory = new LoginPage(driver)
                .loginAs(ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));

        inventory.addToCart("sauce-labs-backpack").addToCart("sauce-labs-bike-light");
        Assert.assertEquals(inventory.getCartCount(), "2");

        CartPage cart = inventory.openCart();
        Assert.assertEquals(cart.getItemCount(), 2);

        CheckoutPage checkout = cart.checkout()
                .fillDetails("Test", "User", "700001")
                .finish();
        Assert.assertEquals(checkout.getConfirmation(), "Thank you for your order!");
    }
}
