package com.nextuple.qa.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();

        // Headless = no visible window = less RAM. Use -Dheadless=false to watch the browser.
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1280,800", "--disable-gpu",
                "--no-sandbox", "--disable-dev-shm-usage");

        // Stop Chrome's "save password" popups from blocking tests
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        // Selenium Manager auto-downloads the correct chromedriver (works on M1)
        return new ChromeDriver(options);
    }
}
