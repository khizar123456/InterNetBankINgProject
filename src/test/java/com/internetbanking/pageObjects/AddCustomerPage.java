package com.internetbanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddCustomerPage extends BasePage {

	public AddCustomerPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a[text()='New Customer']")
	@CacheLookup
	WebElement addcust;

	@FindBy(xpath = "//input[@name=\"name\"]")
	WebElement addname;

	@FindBy(xpath = "//input[@name=\"rad1\"][1]")
	WebElement radio;

	// textarea[@name="addr"]

	@FindBy(xpath = "//input[@name=\"rad1\"][1]")
	WebElement area;

	@FindBy(xpath = "//input[@name=\"dob\"]")
	WebElement addob;

	@FindBy(xpath = "//input[@name=\"city\"]")
	WebElement txtcity;

	@FindBy(xpath = "//input[@name=\"state\"]")
	WebElement txtste;

	@FindBy(xpath = "//input[@name=\"pinno\"]")
	WebElement pincode;

	@FindBy(xpath = "//input[@name=\"telephoneno\"]")
	WebElement tele;

	@FindBy(xpath = "	//input[@name=\"emailid\"]")
	WebElement email;

	@FindBy(xpath = "//input[@value=\"Submit\"]")
	WebElement submit;
	

	public void clickadd() {
		addcust.click();
	}

	public void addnm(String addnm) {

		addname.sendKeys(addnm);
	}

	public void rad(String radl) {
		radio.sendKeys(radl);
	}

	public void dob(String mm, String dd, String yy) {
		addob.sendKeys(mm);
		addob.sendKeys(dd);
		addob.sendKeys(yy);
	}

	public void area1(String ar) {
		area.sendKeys(ar);
	}

	public void city(String cit) {
		txtcity.sendKeys(cit);
	}

	public void state(String st) {
		txtste.sendKeys(st);
	}

	public void pin(String pinc) {
		pincode.sendKeys(String.valueOf(pinc));
	}

	public void tel(String tel) {
		tele.sendKeys(tel);
	}

	public void em(String eml) {
		email.sendKeys(eml);
	}

	public void sb() {
		submit.click();
	}
}
