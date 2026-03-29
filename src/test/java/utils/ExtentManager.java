package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extentReports;

    public static ExtentReports getInstance() {

        if (extentReports == null){
            ExtentSparkReporter reporter = new ExtentSparkReporter("target/reports/extent-report.html");

            reporter.config().setReportName("Automation Report");
            reporter.config().setDocumentTitle("Test Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
        }
    return extentReports;
    }
}
