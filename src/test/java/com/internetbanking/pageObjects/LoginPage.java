package com.internetbanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver ldriver;

	public LoginPage(WebDriver rdriver) {
		ldriver = rdriver;

		PageFactory.initElements(rdriver, this);

	}

	// Locator
	@FindBy(name = "uid")
	WebElement txtusername;

	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement txtpassword;

	@FindBy(name = "btnLogin")
	WebElement btnLogin;
	
	@FindBy(xpath="//a[text()='Log out']")
	WebElement logout;

	// action method
	public void setusername(String username) {
		txtusername.sendKeys(username);
	}

	public void setpassword(String password) {
		txtpassword.sendKeys(password);
	}

	public void setbutton() {
		btnLogin.click();
	}

	public void logout()
	{
		logout.click();
	}
}
