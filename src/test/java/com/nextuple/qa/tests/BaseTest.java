package com.nextuple.qa.tests;

import com.nextuple.qa.utils.ConfigReader;
import com.nextuple.qa.utils.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.create();
        driver.get(ConfigReader.get("ui.base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                try {
                    File shot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    Path dir = Path.of("target", "screenshots");
                    Files.createDirectories(dir);
                    Files.copy(shot.toPath(), dir.resolve(result.getName() + ".png"),
                            StandardCopyOption.REPLACE_EXISTING);
                } catch (Exception ignored) { }
            }
            driver.quit();   // always close browser to free RAM
        }
    }
}
