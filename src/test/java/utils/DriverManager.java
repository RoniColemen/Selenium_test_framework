package utils;

import org.openqa.selenium.WebDriver;

//DriverManager gives each parallel test its own WebDriver and never let them touch each other.
public class DriverManager {
//DriverManager uses ThreadLocal to ensure each parallel test thread maintains its own WebDriver
//instance, preventing shared state and race conditions during execution
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver driverInstance) {
        driver.set(driverInstance);
    }

    public static void unload(){
        driver.remove();
    }
}
