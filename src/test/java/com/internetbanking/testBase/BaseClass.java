package com.internetbanking.testBase;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.internetbanking.utilities.ReadConfig;

public class BaseClass {
	ReadConfig config = new ReadConfig();

	public static Logger log;
	public String baseURL = config.getApplicationUrl();
	public String username = config.getusername();
	public String password = config.getpass();
	public static WebDriver driver;

	@Parameters("browser")
	@BeforeClass
	public void setup(String br) {

//		log = Logger.getLogger("Internetbanking");
//		PropertyConfigurator.configure("log4j.properties");

		if (br.equals("chrome")) {
			driver = new ChromeDriver();

		} else if (br.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (br.equals("edge")) {

			driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(baseURL);
		driver.manage().window().maximize();
		
		
		

	}

	@AfterClass
	public void teardown() {
		driver.quit();
	}

	public void capturess(WebDriver driver, String tname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir") + "/Screenshots/" + tname + ".png");
		FileUtils.copyFile(src, target);
		System.out.println("ScreenShot taken");

	}

	public String randomstring() {
		String gen = RandomStringUtils.randomAlphabetic(5);
		return gen;
	}

}
