package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckBoxPage;
import utils.DriverManager;

public class CheckBoxTest extends tests.BaseTest{

    @Test
    public void fillChecks(){
        CheckBoxPage cp = new CheckBoxPage();
        cp.openCheckBoxesLink();
        System.out.println(cp.getCheckBoxCount());
        cp.clickBoxes();
    }

    @Test
    public void openCheckboxes(){
        CheckBoxPage cp = new CheckBoxPage();
        cp.openCheckBoxesLink();
        String title = DriverManager.getDriver().getTitle();
        System.out.println(title);
        Assert.assertEquals(title, "The Internet");
    }
}