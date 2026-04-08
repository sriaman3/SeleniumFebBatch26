package org.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Page Object Model(POM) ==> Encapsulation
//Page Object Model(POM) ==> Encapsulation
public class LoginPage {
	
	 WebDriver driver;

	 private  By email = By.id("input-email");
	 private By password = By.id("input-password");
	 private  By loginBtn = By.xpath("//input[@value='Login']");
	 private By forgotLink = By.linkText("Forgotten Password");

	   public LoginPage(WebDriver driver) {
	       this.driver = driver;
	   }

	   public void login(String user, String pass) {
	       driver.findElement(email).sendKeys(user);
	       driver.findElement(password).sendKeys(pass);
	       driver.findElement(loginBtn).click();
	   }

	   public void clickForgotPassword() {
	       driver.findElement(forgotLink).click();
	   }


}
