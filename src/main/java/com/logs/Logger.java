package com.logs;

import org.openqa.selenium.WebDriver;

public class Logger {
	public  WebDriver driver;
	public  String log;

	protected void log(String message) {
		System.out.println(message);
	}
	protected String logExtent(String log, String message) {
		System.out.println(message);
		String logMessage = log+"<br />"+message+"<br />";
		return logMessage;
	}
	protected void capture(String name) {
		System.out.println("cannot take screenshot "+ name);
	}
}
