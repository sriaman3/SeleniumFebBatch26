package org.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	
	WebDriver driver;

	  private By registerLink = By.xpath("//aside[@id='column-right']//a[text()='Register']");
	  private By firstName = By.id("input-firstname");
	  private By lastName = By.id("input-lastname");
	  private By email = By.id("input-email");
	  private By telephone = By.id("input-telephone");
	  private By password = By.id("input-password");
	  private By confirmPassword = By.id("input-confirm");
	  private By agree = By.name("agree");
	  private By continueBtn = By.xpath("//input[@value='Continue']");

	   public RegisterPage(WebDriver driver) {
	       this.driver = driver;
	   }

	   public void registerUser(String fn, String ln, String em, String tel, String pwd) {

	       driver.findElement(registerLink).click();

	       driver.findElement(firstName).sendKeys(fn);
	       driver.findElement(lastName).sendKeys(ln);
	       driver.findElement(email).sendKeys(em);
	       driver.findElement(telephone).sendKeys(tel);
	       driver.findElement(password).sendKeys(pwd);
	       driver.findElement(confirmPassword).sendKeys(pwd);

	       driver.findElement(agree).click();
	       driver.findElement(continueBtn).click();
	   }


}
