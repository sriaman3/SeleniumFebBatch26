package com.opencart.tests;

import org.opencart.pages.ForgotPasswordPage;
import org.opencart.pages.LoginPage;
import org.testng.annotations.Test;

import com.opencart.base.BaseTest;

public class ForgotPasswordTest extends BaseTest{
	
	@Test
	   public void forgotPasswordTest() {

	       LoginPage lp = new LoginPage(driver);
	       lp.clickForgotPassword();

	       ForgotPasswordPage fp = new ForgotPasswordPage(driver);

	   }


}
