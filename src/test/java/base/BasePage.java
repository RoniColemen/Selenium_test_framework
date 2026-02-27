package base;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class BasePage {
//Why BasePage: Common waits and actions are abstracted into a BasePage to avoid duplication.
//              Also allows us to create custom methods which will be reusable later on
    protected WebDriverWait wait;


    public BasePage(){
        wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(10)
        );
    }

    protected void waitAndType(By locator, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                .sendKeys(text);
    }

    protected void waitAndClick(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator))
                .click();
    }

    protected String waitAndGetText(By locator){
        return  wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                .getText();
    }
}
