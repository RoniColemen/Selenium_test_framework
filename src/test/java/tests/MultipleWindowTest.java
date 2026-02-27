package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MultipleWindowPage;

public class MultipleWindowTest extends BaseTest{

    @Test
    public void windowTest(){
        MultipleWindowPage mw = new MultipleWindowPage();
        mw.clickWindowsLink();
        String pTitle = mw.validateParentWindow();
        Assert.assertEquals(pTitle, "Opening a new window");
        mw.switchToNewWindow();
        String cTtile = mw.validateChildWindow();
        Assert.assertEquals(cTtile, "New Window");
    }
}
