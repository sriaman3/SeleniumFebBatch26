package com.opencart.tests;

import org.opencart.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.opencart.base.BaseTest;

public class RegisterTest extends BaseTest{

	@Test
	   public void registerUserTest() {

	       RegisterPage rp = new RegisterPage(driver);

	       rp.registerUser(
	               "John",
	               "Doe",
	               "john" + System.currentTimeMillis() + "@gmail.com",
	               "9999999999",
	               "Password123"
	       );
	       
	       Assert.assertTrue(driver.getCurrentUrl().contains("success"));
	}
	
}
