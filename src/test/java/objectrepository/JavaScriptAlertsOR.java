package objectrepository;

import org.openqa.selenium.By;

public class JavaScriptAlertsOR {

    public static final By alertsLink = By.xpath("//a[@href='/javascript_alerts']");

    public static final By pageHeader = By.xpath("//div[@class='example']/h3");

    public static final By jsAlertBtn = By.xpath("//button[@onclick='jsAlert()']");

    public static final By jsConfirmBtn = By.xpath("//button[@onclick='jsConfirm()']");

    public static final By jsPromptBtn = By.xpath("//button[@onclick='jsPrompt()']");

    public static final By resultField = By.xpath("//p[@id='result']");
}
