package com.webDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.services.ServiceTemplate;
import com.utils.Constants;
import com.utils.LimitBrowser;
import com.utils.ResponseFromPage;

public class GlobalDriver {
	private WebDriver driver;
	private String testName;
	private String browser;
	private String parallelMode;
	private static Set<WebDriver> driverSet = new HashSet<WebDriver>();
	private static Set<LimitBrowser> limitBrowserSet = new HashSet<LimitBrowser>();
		
	public GlobalDriver(String browser,String parallelMode,String xmlTestName) throws Exception{
		this.parallelMode = parallelMode;
		this.browser = browser;
		this.testName = xmlTestName.replace(" ", "_").replace(":","_");
	
	}
	public WebDriver getDriver() {
		switch(browser) {
		case "chrome":
			if(Constants.MODE_OF_EXECUTION.equals("devops")) {
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=new");
				driver = new ChromeDriver(options);
			}
			else {
				driver = new ChromeDriver();
			}	
			break;
		case "edge":
			if(Constants.MODE_OF_EXECUTION.equals("devops")) {
				EdgeOptions options = new EdgeOptions();
				options.addArguments("--headless=new");
				driver = new EdgeDriver(options);
			}
			else {
				driver = new EdgeDriver();
			}
			break;
		case "firefox":
				FirefoxProfile profile = new FirefoxProfile();
				profile.setPreference("marionette",true);
				FirefoxOptions options = new FirefoxOptions();
				options.setProfile(profile);
			if(Constants.MODE_OF_EXECUTION.equals("devops")) {
				options.addArguments("--headless");
				System.setProperty("webdriver.gecko.driver","src/main/resources/drivers/geckodriver.exe");
				driver = new FirefoxDriver(options);			
			}
			else {
				System.setProperty("webdriver.gecko.driver","src/main/resources/drivers/geckodriver.exe");
				driver = new FirefoxDriver(options);
			}
			break;
		}
		if(Constants.MODE_OF_EXECUTION.equals("devops")) {
			driver.manage().window().setSize(new Dimension(1920, 1080));
		}
		else {
			driver.manage().window().maximize();
		}
//		driver.manage().window().setSize(new Dimension(1920, 1080));
//		driver.manage().window().maximize();
//		driver.manage().deleteAllCookies();		
		return driver;		
	}
	public WebDriver getDriverWithDownLoadFolder() throws Exception {
		manageFolders();
		switch(browser) {
		case "chrome":
			driver = new ChromeDriver(getChromeOptions());	
			break;
		case "edge":
			driver = new EdgeDriver(getEdgeOptions());
			break;
		case "firefox":
			System.setProperty("webdriver.gecko.driver","src/main/resources/drivers/geckodriver.exe");
			driver = new FirefoxDriver(getFirefoxOptions());
			break;
		}
		if(Constants.MODE_OF_EXECUTION.equals("devops")) {
			driver.manage().window().setSize(new Dimension(1920, 1080));
		}
		else {
			driver.manage().window().maximize();
		}
//		driver.manage().deleteAllCookies();		
		return driver;
	}
	public WebDriver getDriverSingleDriven() throws Exception{
		WebDriver driver = null;
		boolean isPresent = false;
		System.out.println("Parallel mode is "+parallelMode);
		if (parallelMode.equals("tests")||parallelMode.equals("none")) {
			for (LimitBrowser l:limitBrowserSet) {
				if(l.getTestName().equals(testName)) {
					driver = l.getDriver();
					isPresent = true;
				}			
			}
			if(isPresent==false) {
				driver = getDriverWithDownLoadFolder();
				driverSet.add(driver);
				limitBrowserSet.add(new LimitBrowser(testName,driver));
			}	
		}
		else {
			driver = getDriverWithDownLoadFolder();
			driverSet.add(driver);
		}
		System.out.println("driver in single drivern is "+driver);
		return driver;
	}
	public  void qutitBrowser(WebDriver driver) {
		ResponseFromPage r;
		System.out.println("quit the given browser.... ");	
			ServiceTemplate st = new ServiceTemplate(driver);
			try {
				r=st.logOutSitecoreBackendAtEnd();
				System.out.println(r.getMessage());
			} catch (Exception e) {
				System.out.println("sitecore logout has exception in single driven");
			}
			if(((RemoteWebDriver)driver).getSessionId()!=null) {
				driver.quit();
			}
			else {
				System.out.println("driver  is closed already closed in single driven");
			}				
	}
	private  ChromeOptions getChromeOptions() {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.extensions_to_open", "application/msword;"
											   + "application/ms-doc;"
											   + "application/doc;"
											   + "application/pdf;text/plain;"
											   + "application/text;text/xml;"
											   + "application/xml");
		prefs.put("profile.default_content_settings.popups", 0);
		prefs.put("download.default_directory",Constants.AUTOMATION_DOWNLOADS_PATH+testName);
		prefs.put("download.prompt_for_download", false);
		prefs.put("safebrowsing.enabled",true);
		options.setExperimentalOption("prefs", prefs);
		options.addArguments("--safebrowsing-disable-download-protection");
		options.addArguments("safebrowsing-disable-extension-blacklist");
		if(Constants.MODE_OF_EXECUTION.equals("devops")) {
			options.addArguments("--headless=new");
		}
		return options;	
	}
	private  EdgeOptions getEdgeOptions() {
		EdgeOptions options = new EdgeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.extensions_to_open", "application/msword;"
											   + "application/ms-doc;"
											   + "application/doc;"
											   + "application/pdf;text/plain;"
											   + "application/text;text/xml;"
											   + "application/xml");
		prefs.put("profile.default_content_settings.popups", 0);
		prefs.put("download.default_directory",Constants.AUTOMATION_DOWNLOADS_PATH+testName);
		prefs.put("download.prompt_for_download", false);
		prefs.put("safebrowsing.enabled", true);
		options.setExperimentalOption("prefs", prefs);
		options.addArguments("start-maximized");
		options.addArguments("--safebrowsing-disable-download-protection");
		options.addArguments("safebrowsing-disable-extension-blacklist");
		if(Constants.MODE_OF_EXECUTION.equals("devops")) {
			options.addArguments("--headless=new");
		}
		return options;	
	}
	private  FirefoxOptions getFirefoxOptions() {
		FirefoxOptions options = new FirefoxOptions();
//		ProfilesIni profileIni = new ProfilesIni();
//		FirefoxProfile profile = profileIni.getProfile("default");
		FirefoxProfile profile = new FirefoxProfile();
		profile.setPreference("browser.download.folderList", 2);
		profile.setPreference("browser.download.dir", Constants.AUTOMATION_DOWNLOADS_PATH+testName);
		profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/msword;"
																	  + "application/ms-doc;"
																	  + "application/doc;"
																	  + "application/pdf;text/plain;"
																	  + "application/text;text/xml;"
																	  + "application/xml");
		profile.setPreference("marionette",true);
		options.setProfile(profile);
		if(Constants.MODE_OF_EXECUTION.equals("devops")) {
			options.addArguments("--headless");
		}
		return options;
	}
    private  void deleteFilesInFolder(String inputPath) throws Exception {
        try {
			Path dir = Paths.get(inputPath); //path to the directory
			Files
			    .walk(dir) // Traverse the file tree in depth-first order
			    .sorted(Comparator.reverseOrder())
			    .forEach(path -> {
			        try {
			            System.out.println("Deleting: " + path);
			            Files.delete(path);  //delete each file or directory
			        } catch (Exception e) {
			            System.out.println(e.getMessage());
			        }
			    });
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
    }
	public  void closeAllTabsExceptFirst(WebDriver driver) throws Exception {
	     ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
	     if(windowHandles.size()>1) {
		     for(int i=1;i<windowHandles.size();i++) {
		    	 driver.switchTo().window(windowHandles.get(i));
		    	 Thread.sleep(500);
		    	 driver.close();
		     }
	     }
	     	driver.switchTo().window(windowHandles.get(0));
	}
	private void manageFolders() throws Exception{
		try {
			Files.createDirectory(Paths.get(Constants.AUTOMATION_DOWNLOADS_PATH));
			System.out.println(Constants.AUTOMATION_DOWNLOADS_PATH+" is created successfully");
			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println("there is an error creating main folder : "+e.getMessage());
		}
		finally {
			System.out.println("crossed stage 1 of download folder");
		}
		try {
			deleteFilesInFolder(Constants.AUTOMATION_DOWNLOADS_PATH+testName);
			System.out.println(Constants.AUTOMATION_DOWNLOADS_PATH+testName+" files are deleted successfully");
			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println("there is an error in deleting files in folder : "+e.getMessage());
		}
		finally {
			System.out.println("crossed stage 2 of download folder");
		}
		try {
			Files.deleteIfExists(Paths.get(Constants.AUTOMATION_DOWNLOADS_PATH+testName));
			System.out.println(Constants.AUTOMATION_DOWNLOADS_PATH+testName+" files deleted successfully");
			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println("there is an error in deleting folder : "+e.getMessage());
		}
		finally {
			System.out.println("crossed stage 3 of download folder");
		}
		try {
			Files.createDirectory(Paths.get(Constants.AUTOMATION_DOWNLOADS_PATH+testName));
			System.out.println(Constants.AUTOMATION_DOWNLOADS_PATH+testName+" created subfolder successfully");
			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println("there is an error creating sub folder : "+e.getMessage());
		}
		finally {
			System.out.println("crossed stage 4 of download folder");
		}
		System.out.println(Constants.AUTOMATION_DOWNLOADS_PATH+testName+" is created successfully");
	}

}
