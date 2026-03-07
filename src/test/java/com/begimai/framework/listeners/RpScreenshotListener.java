package com.begimai.framework.listeners;

import com.begimai.framework.core.driver.DriverManager;
import com.epam.reportportal.message.ReportPortalMessage;
import com.epam.reportportal.service.ReportPortal;
import com.epam.reportportal.utils.files.ByteSource;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Date;

public class RpScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            byte[] bytes = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            ReportPortalMessage rpm = new ReportPortalMessage(
                    ByteSource.wrap(bytes),
                    "image/png",
                    "Screenshot on failure: " + result.getName()
            );
            ReportPortal.emitLog(rpm, "ERROR", new Date());

        } catch (Exception e) {
            ReportPortal.emitLog("Failed to create screenshot: " + e, "ERROR", new Date());
        }
    }
}
