package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import  utils.ExtentManager;
import com.aventstack.extentreports.*;
import utils.ScreenShotUtil;

import java.io.File;

public class TestListener implements ITestListener {

    private static ExtentReports extentReports = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result){
        ExtentTest extentTest = extentReports.createTest(result.getMethod().getMethodName(),
                 result.getMethod().getDescription());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result){
        test.get().pass("Test Passed");
    }


    @Override
    public void onTestFailure(ITestResult result){
        test.get().fail(result.getThrowable());
        String screenShotPath = ScreenShotUtil.takeScreenshot(result.getMethod().getMethodName());
        test.get().addScreenCaptureFromPath("screenshots/" + new File(screenShotPath).getName());
    }

    @Override
    public void onFinish(org.testng.ITestContext context){
        extentReports.flush();
    }
}
