package com.malithi.driver;

import com.malithi.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void initDriver() {

        String browser = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        int timeout = Integer.parseInt(ConfigReader.get("timeout"));

        switch (browser.toLowerCase()) {

            case "chrome":

                ChromeOptions options = new ChromeOptions();

                options.addArguments("--start-maximized");

                if (headless) {
                    options.addArguments("--headless=new");
                }

                driver.set(new ChromeDriver(options));
                break;

            default:
                throw new RuntimeException("Unsupported browser : " + browser);

        }

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeout));

    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }

    }

}