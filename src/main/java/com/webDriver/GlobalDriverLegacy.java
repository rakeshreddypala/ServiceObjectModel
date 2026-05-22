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

public class GlobalDriverLegacy {
	private static GlobalDriverLegacy globalDriver;
	private static WebDriver driver;
	private static Set<WebDriver> driverSet = new HashSet<WebDriver>();
	private static Set<LimitBrowser> limitBrowserSet = new HashSet<LimitBrowser>();
	private static String testName;

	private GlobalDriverLegacy(String selectedBrowser) throws Exception{
		manageFolders();
		switch(selectedBrowser) {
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
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	public  synchronized static GlobalDriverLegacy getGlobalDriver() {
		return globalDriver;
	}
	public synchronized static void setGlobalDriver(String selectedBrowser) throws Exception {
		globalDriver = new GlobalDriverLegacy(selectedBrowser);
	}
	public  synchronized WebDriver getDriver() {
		return driver;
	}
	public synchronized static WebDriver selectBrowser(String browserFromFeature,String parallelMode,String xmlTestName) throws Exception {
		boolean isPresent = false;
		LimitBrowser limitBrowserFlush = null;
		System.out.println("Parallel mode is "+parallelMode);
		if (parallelMode.equals("tests")||parallelMode.equals("none")) {
			for (LimitBrowser l:limitBrowserSet) {
				if(l.getTestName().equals(xmlTestName)) {
					qutitBrowser(l.getDriver());
					limitBrowserFlush = l;					
					break;
				}			
			}
			if(limitBrowserFlush!=null) {
				limitBrowserSet.remove(limitBrowserFlush);
			}
			if(isPresent==false) {
				testName = xmlTestName.replace(" ", "_").replace(":","_");
				System.out.println("test name is "+testName);
				setGlobalDriver(browserFromFeature);
				driverSet.add(driver);
				limitBrowserSet.add(new LimitBrowser(xmlTestName,driver));
				System.out.println(xmlTestName);
				System.out.println(driver);
			}	
		}
		else {
			setGlobalDriver(browserFromFeature);
			driverSet.add(driver);
		}
		System.out.println("driver is "+driver);
		return driver;
	}
	public static void qutitBrowser() {
		ResponseFromPage r;
		System.out.println("quit all the browsers.... ");	
		for(LimitBrowser l:limitBrowserSet) {
			ServiceTemplate st = new ServiceTemplate(l.getDriver());
			try {
				r=st.logOutSitecoreBackendAtEnd();
				System.out.println(r.getMessage());
			} catch (Exception e) {
				System.out.println("sitecore logout has exception ");
			}
			if(((RemoteWebDriver)l.getDriver()).getSessionId()!=null) {
				l.getDriver().quit();
			}
			else {
				System.out.println("driver has already closed in multi driver");
			}
			
		}		
	}
	public static void qutitBrowser(WebDriver driver) {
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
	private static ChromeOptions getChromeOptions() {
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
	private static EdgeOptions getEdgeOptions() {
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
	private static FirefoxOptions getFirefoxOptions() {
		FirefoxOptions options = new FirefoxOptions();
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
			options.addArguments("--headless=new");
		}
		return options;
	}
    private static void deleteFilesInFolder(String inputPath) throws Exception {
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
	public static void closeAllTabsExceptFirst(WebDriver driver) throws Exception {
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
