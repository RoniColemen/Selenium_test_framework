package pages;
import objectrepository.JavaScriptAlertsOR;
import base.BasePage;

public class JavaScriptAlertsPage extends BasePage {

    public void openAlertsLink(){
        waitAndClick(JavaScriptAlertsOR.alertsLink);
    }

    public String getPageHeader(){
        return waitAndGetText(JavaScriptAlertsOR.pageHeader);
    }

    public String getResultsText(){
        return waitAndGetText(JavaScriptAlertsOR.resultField);
    }

    public void clickjsAlertBtn(){
        waitAndClick(JavaScriptAlertsOR.jsAlertBtn);
    }

    public void clickjsConfirmBtn(){
        waitAndClick(JavaScriptAlertsOR.jsConfirmBtn);
    }

    public void clickjsPromptBtn(){
        waitAndClick(JavaScriptAlertsOR.jsPromptBtn);
    }

}
