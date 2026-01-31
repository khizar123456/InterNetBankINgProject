package com.internetbanking.testcases;

import java.io.IOException;


import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.internetbanking.pageObjects.LoginPage;
import com.internetbanking.testBase.BaseClass;
import com.internetbanking.utilities.ExcelUtil;

public class tc_LoginDDT_002 extends BaseClass {

	@Test(dataProvider = "loginData")
	public void loginDDt(String user, String pass) throws InterruptedException {

		LoginPage lp = new LoginPage(driver);
		lp.setusername(user);
		lp.setpassword(pass);
		lp.setbutton();

		Thread.sleep(3000); 

		if (isAlert() == true) {
			driver.switchTo().alert().accept();
			driver.switchTo().defaultContent();
			Assert.assertTrue(false);
		} else {
			Assert.assertTrue(true);
			lp.logout();
			Thread.sleep(3000);

			driver.switchTo().alert().accept();// close alert
			driver.switchTo().defaultContent();

		}

	}

	public boolean isAlert() // alert us presient or not

	{
		try {

			driver.switchTo().alert();
			return true;

		} catch (Exception e) {
			return false;
		}

	}

	@DataProvider(name = "loginData")
	Object[][] getData() throws IOException {
		String path = "C:\\Workspaces\\1-sep\\InternetBanking\\src\\test\\java\\com\\internetbanking\\testdata\\DataDrivenTest.xlsx";
		int rownum = ExcelUtil.getrowCount(path, "Sheet1");
		int cellnum = ExcelUtil.getcellCount(path, "Sheet1", 1);

		String logindata[][] = new String[rownum][cellnum];

		for (int i = 1; i < rownum; i++) {
			for (int c = 0; c < cellnum; c++) {
				logindata[i - 1][c] = ExcelUtil.getcellData(path, "Sheet1", i, c);
			}
		}
		return logindata;

	}

}
