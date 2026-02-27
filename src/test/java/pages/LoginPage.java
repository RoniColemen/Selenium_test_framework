package pages;

import base.BasePage;
import objectrepository.LoginPageOR;
import utils.DriverManager;

public class LoginPage extends BasePage {

    public void openLoginPage(){
        waitAndClick(LoginPageOR.formAuth);
    }

    public String getPageTitle(){
        return DriverManager.getDriver().getTitle();
    }

    public void login(String username, String password){
        waitAndType(LoginPageOR.userName, username);
        waitAndType(LoginPageOR.password, password);
        waitAndClick(LoginPageOR.loginBtn);
    }

    public String getToasterMessage(){
        return waitAndGetText(LoginPageOR.errorMessage);
    }

    public String getHeaderLogin(){
        return waitAndGetText(LoginPageOR.secrureAreaTitle);
    }
}
