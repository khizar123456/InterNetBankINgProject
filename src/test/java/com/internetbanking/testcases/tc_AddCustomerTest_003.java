package com.internetbanking.testcases;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.internetbanking.pageObjects.AddCustomerPage;
import com.internetbanking.pageObjects.LoginPage;
import com.internetbanking.testBase.BaseClass;

public class tc_AddCustomerTest_003 extends BaseClass {

	@Test()
	public void addNewCust() throws InterruptedException, IOException {
		LoginPage lp = new LoginPage(driver);
		lp.setusername(username);
		lp.setpassword(password);
		lp.setbutton();

		Thread.sleep(3000);

		AddCustomerPage pg = new AddCustomerPage(driver);
		pg.clickadd();
		pg.addnm("khizar");
		pg.rad("male");
		pg.dob("10", "15", "1998");
		pg.area1("India");
		pg.city("Mumbai");
		pg.state("Maha");
		pg.pin("400612");
		pg.tel("7506526610");
		String email = randomstring() + "@gmail.com";
		pg.em(email);

		pg.sb();

		if (driver.getPageSource().contains("Customer Registred Successfully")) {
			
			Assert.assertTrue(true);

		} else {
			
			
			capturess(driver, "addNewCust");
			Assert.assertTrue(false);
			
		}

	}

	
}
