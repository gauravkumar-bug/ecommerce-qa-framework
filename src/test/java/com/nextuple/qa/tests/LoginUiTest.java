package com.nextuple.qa.tests;

import com.nextuple.qa.pages.InventoryPage;
import com.nextuple.qa.pages.LoginPage;
import com.nextuple.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginUiTest extends BaseTest {

    @Test(groups = "ui", description = "TC_UI_01 valid login shows product list")
    public void validLogin() {
        InventoryPage page = new LoginPage(driver)
                .loginAs(ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));
        Assert.assertEquals(page.getTitle(), "Products");
    }

    @Test(groups = "ui", description = "TC_UI_02 wrong password shows error")
    public void invalidPassword() {
        String msg = new LoginPage(driver)
                .loginExpectingError("standard_user", "wrong_pass").getErrorMessage();
        Assert.assertTrue(msg.contains("do not match"), "Actual message: " + msg);
    }

    @Test(groups = "ui", description = "TC_UI_03 locked user cannot login")
    public void lockedUser() {
        String msg = new LoginPage(driver)
                .loginExpectingError("locked_out_user", "secret_sauce").getErrorMessage();
        Assert.assertTrue(msg.contains("locked out"), "Actual message: " + msg);
    }
}
