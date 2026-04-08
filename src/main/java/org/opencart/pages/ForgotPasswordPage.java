package org.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {
	
	 WebDriver driver;

	   By email = By.id("input-email");
	   By continueBtn = By.xpath("//input[@value='Continue']");

	   public ForgotPasswordPage(WebDriver driver) {
	       this.driver = driver;
	   }

	   public void resetPassword(String mail) {
	       driver.findElement(email).sendKeys(mail);
	       driver.findElement(continueBtn).click();
	   }


}
