package com.opencart.base;

import org.opencart.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.opencart.utils.DriverFactory;

public class BaseTest {
	
	protected WebDriver driver;
	protected LoginPage lp;

	   @BeforeMethod
	   public void setup() {
	       driver = DriverFactory.initDriver();
	       driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	       
	       lp= new LoginPage(driver);
	   }

	   @AfterMethod
	   public void tearDown() {
	       driver.quit();
	   }


}
