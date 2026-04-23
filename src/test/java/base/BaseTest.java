package base;

import org.openqa.selenium.WebDriver;

import utils.DriverFactory;

public class BaseTest {

    public static WebDriver driver;

    public void initDriver() {
    driver = DriverFactory.initDriver();

    if (driver == null) {
        throw new RuntimeException("Driver not initialized!");
    }
}

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}