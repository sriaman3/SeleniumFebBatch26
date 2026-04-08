package com.opencart.tests;

import org.opencart.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.opencart.base.BaseTest;
import com.opencart.utils.ExcelUtil;

public class LoginTest extends BaseTest {
	
	@Test
	   public void validLoginTest() throws InterruptedException {

	       String email = ExcelUtil.getCellData("testdata/OpenCartTestData.xlsx","login", 1, 0);
	       String pass = ExcelUtil.getCellData("testdata/OpenCartTestData.xlsx","login", 1, 1);

	       lp.login(email, pass);
	       
	       Thread.sleep(2000);
	       
	       //Assert.assertEquals(driver.getCurrentUrl(), "https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	       
	       Assert.assertTrue(driver.getCurrentUrl().contains("account/logins"));
	   }


}
