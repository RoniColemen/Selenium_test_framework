package pages;

import base.BasePage;
import objectrepository.CheckBoxOR;
import org.openqa.selenium.WebElement;
import utils.DriverManager;
import java.util.List;

public class CheckBoxPage extends BasePage {

    //opens the link
    public void openCheckBoxesLink(){
        waitAndClick(CheckBoxOR.checkBoxesLink);
    }

    //gets the count
    public int getCheckBoxCount(){
        List<WebElement> list  = DriverManager.getDriver().findElements(CheckBoxOR.boxes);
        return list.size();
    }

    //clicks on the checkboxes through a for loop also checks if the checkBoxes are not selected ones
    public void clickBoxes(){
        List<WebElement> list = DriverManager.getDriver().findElements(CheckBoxOR.boxes);
        for (WebElement w : list){
            if(!w.isSelected()){
                w.click();
            }
        }
    }
}