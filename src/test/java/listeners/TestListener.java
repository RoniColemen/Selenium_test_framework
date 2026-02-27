package listeners;

import io.cucumber.java.it.Ma;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;

import java.util.Map;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result){
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest){
            BaseTest baseTest = (BaseTest) testClass;

            Object[] params = result.getParameters();
            String username = "unknown";

            if (params.length > 0 && params[0] instanceof Map){
                Map<String, String> data = (Map<String, String>) params[0];
                username= data.get("username");
            }

            String fileName = result.getMethod().getMethodName()
                    +"_" + username
                    +"_" + System.currentTimeMillis();

            baseTest.takeScreenshot(fileName);
        }
    }
}
