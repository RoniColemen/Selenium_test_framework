package tests;
import org.openqa.selenium.io.FileHandler;
import utils.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import utils.ExcelReader;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class BaseTest {

    WebDriver driver;

    protected final static String Base_url = "https://the-internet.herokuapp.com";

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

//    @Test
//    public void Test() throws IOException {
//        List<Map<String, String>> data =  ExcelReader.readLoginData();
//        for (Map<String, String> row : data){
//            System.out.println(row);
//        }
//    }

    public String takeScreenshot(String fileName){
        TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
        File src = ts.getScreenshotAs(OutputType.FILE);

        String path = "target/screenshots/"+ fileName +".png";
        File dest = new File(path);

        try {
            FileHandler.copy(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }


    @AfterMethod
    public void tearDown(){
        //Thread-safe calls in teardown
        DriverManager.getDriver().quit();
        DriverManager.unload();
    }
}