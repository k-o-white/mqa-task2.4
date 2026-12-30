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
        String textBefore = driver.findElement(Locator.TEXT_CHANGED).getText();
        driver.findElement(Locator.INPUT).clear();
        driver.findElement(Locator.BUTTON_CHANGE).click();
        String textAfter = driver.findElement(Locator.TEXT_CHANGED).getText();
        assertEquals(textBefore, textAfter);
    }

    @Test
    public void testNewActivity() {
        driver.findElement(Locator.INPUT).sendKeys("Netology");
        driver.findElement(Locator.BUTTON_ACTIVITY).click();
        String textAfter = driver.findElement(Locator.ACTIVITY_TEXT).getText();
        assertEquals("Netology", textAfter);
    }

    @AfterEach
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}