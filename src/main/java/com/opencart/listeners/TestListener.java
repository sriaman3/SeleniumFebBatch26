package com.opencart.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.opencart.utils.DriverFactory;
import com.opencart.utils.ScreenshotUtil;

public class TestListener implements ITestListener{
	
	public void onTestFailure(ITestResult result) {

        //Object testClass = result.getInstance();
        WebDriver driver = DriverFactory.getDriver();

        String testName = result.getName();
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testName);

        System.out.println("Screenshot saved at: " + screenshotPath);
    }

}
