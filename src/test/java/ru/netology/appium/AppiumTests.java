package ru.netology.appium;

import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppiumTests {
    private AppiumDriver driver;
    private Locator locator;

    @BeforeEach
    public void createDriver() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "any name");
        capabilities.setCapability("appium:appPackage", "ru.netology.testing.uiautomator");
        capabilities.setCapability("appium:appActivity", "ru.netology.testing.uiautomator.MainActivity");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        driver = new AppiumDriver(
                new URL("http://127.0.0.1:4723/"),
                capabilities
        );
    }

    @Test
    public void testEmptyText() {
        Locator locator = new Locator(driver);
        String textBefore = locator.textChanged.getText();
        locator.input.clear();
        locator.buttonChange.click();
        String textAfter = locator.textChanged.getText();
        assertEquals(textBefore, textAfter);
    }

    @Test
    public void testNewActivity() {
        Locator locator = new Locator(driver);
        locator.input.sendKeys("Netology");
        locator.buttonActivity.click();
        String textAfter = locator.activityText.getText();
        assertEquals("Netology", textAfter);
    }

    @AfterEach
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}