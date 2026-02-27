package pages;

import base.BasePage;
import objectrepository.MultipleWindowsOR;
import utils.DriverManager;

import java.util.Set;

public class MultipleWindowPage extends BasePage {

    public void clickWindowsLink(){
        waitAndClick(MultipleWindowsOR.openMultipleWindowsLink);
    }

    public String validateParentWindow(){
        return waitAndGetText(MultipleWindowsOR.pageHeader);
    }

    public void switchToNewWindow(){

        //Gets the parent window header
        String parentWindow = DriverManager.getDriver().getWindowHandle();

        //clicks on the link
        DriverManager.getDriver()
                .findElement(MultipleWindowsOR.newWindow)
                .click();

        //gets all the windows into a list
        Set<String> allwindows = DriverManager.getDriver().getWindowHandles();

        //iterate over the windows and get to child window
        for(String window : allwindows){
            //Go to the window that is NOT the parent
            if(!window.equals(parentWindow)){
                DriverManager.getDriver()
                        .switchTo()
                        .window(window);
                System.out.println(window);
                break;
            }
        }
    }

    public String validateChildWindow(){
        return waitAndGetText(MultipleWindowsOR.SiblingWindow);
    }

}