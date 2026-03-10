package com.example.config;

import com.codeborne.selenide.WebDriverRunner;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.Augmenter;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumSelenideConfig {

    private static AndroidDriver driver;

    public static void startDriver() throws MalformedURLException {
        if (driver != null) {
            return;
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setPlatformVersion("15")
                .setDeviceName("Tecno Spark Go 2")
                .setUdid("148407055X011411")
                .setAppPackage("com.ilyin.alchemy")
                .setAppActivity("com.ilyin.app_google_core.GoogleAppActivity")
                .setAutoGrantPermissions(true);

        URL appiumServer = new URL("http://127.0.0.1:4723/");

        driver = new AndroidDriver(appiumServer, options);

        WebDriverRunner.setWebDriver(new Augmenter().augment(driver));
    }

    public static void stopDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
        WebDriverRunner.closeWebDriver();
    }
}

