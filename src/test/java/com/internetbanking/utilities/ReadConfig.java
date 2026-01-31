package com.internetbanking.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

	Properties pro;

	// constructor to load file
	public ReadConfig() {
		File src = new File("./Configuration/config.properties");

		try {
			//Read the data frm file
			FileInputStream fis = new FileInputStream(src); // read ,ode
			pro = new Properties();
			pro.load(fis);// load file run time
		} catch (Exception e) {
			System.out.println("Exceptio is :" + e.getMessage());

		}

	}

	// for every variable we need method and return type

	public String getApplicationUrl() {

		String url = pro.getProperty("baseUrl");
		return url;
	}

	public String getusername() {

		String user = pro.getProperty("username");
		return user;
	}

	public String getpass() {

		String pass = pro.getProperty("password");
		return pass;
	}

}
