package tests;

import listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DriverManager;
import utils.ExcelReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Listeners(TestListener.class)
public class LoginTest extends tests.BaseTest{

    @DataProvider(name="LoginTest")
    public Object[][] getLoginTest() throws IOException {
        List<Map<String,String>> dataList = ExcelReader.readLoginData();
        Object[][] data = new Object[dataList.size()][1];

        for(int i =0; i< dataList.size();i++){
            data[i][0] = dataList.get(i);
        }
        return data;
    }


//    @Test
    public void open(){
        LoginPage lp = new LoginPage();
        lp.openLoginPage();
        String actualTitle = lp.getPageTitle();
        Assert.assertEquals("The Internet", actualTitle );
    }

//    @Test
    public void invalidTest(){
        LoginPage lp = new LoginPage();
        lp.openLoginPage();
        lp.login("tom","password");
        String message = lp.getToasterMessage();
        Assert.assertTrue(message.contains("Your username is invalid!"));
    }


    @Test(dataProvider = "LoginTest" , description = "Verify valid test login")
    public void validTest(Map<String,String> data){
        LoginPage lp = new LoginPage();
        lp.openLoginPage();
        lp.login(
                data.get("username"),
                data.get("password")
        );
        String message = lp.getHeaderLogin();
        Assert.assertTrue(message.contains("Secure Area"));
    }

}
