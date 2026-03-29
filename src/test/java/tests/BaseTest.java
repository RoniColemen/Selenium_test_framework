package tests;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Optional;
import utils.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import utils.ExcelReader;
import utils.configReader;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class BaseTest {

    WebDriver driver;

    String Base_url = configReader.get("baseUrl");

    @Parameters("browser")
    @BeforeMethod
    public void setUp(String browser){
        //Here the driver depends upon the testNg.xml file on which driver to be passed
        if(browser.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }else if(browser.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();
        }//Thread-Safe calls
        DriverManager.setDriver(driver);
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().get(Base_url);
    }


    @AfterMethod
    public void tearDown(){
        //Thread-safe calls in teardown
        DriverManager.getDriver().quit();
        DriverManager.unload();
    }





}