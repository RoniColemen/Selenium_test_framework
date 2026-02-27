package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.JavaScriptAlertsPage;
import utils.DriverManager;

public class JavaScriptAlertsTest extends BaseTest{

    @Test
    public void OpenAlertsPage(){
        JavaScriptAlertsPage ap = new JavaScriptAlertsPage();
        ap.openAlertsLink();
        String title = ap.getPageHeader();
        System.out.println(title);
        Assert.assertEquals(title, "JavaScript Alerts");
    }

    @Test
    public void Alert(){
        JavaScriptAlertsPage ap = new JavaScriptAlertsPage();
        ap.openAlertsLink();

        ap.clickjsAlertBtn();
        DriverManager.getDriver().switchTo().alert().accept();
        String res = ap.getResultsText();
        System.out.println(res);
    }

    @Test
    public void Confirm(){
        JavaScriptAlertsPage ap = new JavaScriptAlertsPage();
        ap.openAlertsLink();

        ap.clickjsConfirmBtn();
        DriverManager.getDriver().switchTo().alert().dismiss();
        String res = ap.getResultsText();
        System.out.println(res);

        ap.clickjsConfirmBtn();
        DriverManager.getDriver().switchTo().alert().accept();
        String res2 = ap.getResultsText();
        System.out.println(res2);
    }

    @Test
    public void Prompt(){
        JavaScriptAlertsPage ap = new JavaScriptAlertsPage();
        ap.openAlertsLink();

        ap.clickjsPromptBtn();
        String text = DriverManager.getDriver().switchTo().alert().getText();
        System.out.println(text);
        DriverManager.getDriver().switchTo().alert().sendKeys("This is test prompt");

        DriverManager.getDriver().switchTo().alert().accept();
        String res = ap.getResultsText();
        System.out.println(res);
    }

}
