package com.internetbanking.testcases;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import org.testng.annotations.Test;

import com.internetbanking.pageObjects.LoginPage;
import com.internetbanking.testBase.BaseClass;

public class tc_LoginTest_001 extends BaseClass {

	@Test()
	public void logintest() throws InterruptedException, IOException {
		//log.info("URL  is opened");
		driver.manage().window().maximize();

		LoginPage login = new LoginPage(driver);
		login.setusername(username);
		//log.info("Entered Username");

		login.setpassword(password);
		//log.info("Entered password");

		login.setbutton();
		
System.out.println(driver.getTitle());
		if (driver.getTitle().equals("GTPL Bank Manager HomePage"))
	{
		
			System.out.println("Test Passed!!!");
			Assert.assertTrue(true);
			//log.info("Test passs");

		} else {
		 capturess(driver,"loginTest"); {

			Assert.assertTrue(false);
			//log.info("Test failedd");
			

		}

	}}}


