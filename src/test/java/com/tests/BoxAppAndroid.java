package com.tests;

import static com.webDriver.GlobalDriverLegacy.selectBrowser;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.logs.Logger;
import com.services.BoxAppService;
import com.utils.Constants;
import com.utils.ResponseFromPage;

public class BoxAppAndroid extends Logger {
	public WebDriver driver;
	 ResponseFromPage responseFromPage;
	 BoxAppService  boxAppService;
	 public String log="";

	 	
	@BeforeClass
	@Parameters({"browser"})
	public void specifications(String browser, ITestContext context)throws Throwable {
		driver = selectBrowser(browser,context.getSuite().getXmlSuite().getParallel().toString(),context.getName());
		//getGlobalDriver().getDriver();
		super.driver = driver;
		boxAppService = new BoxAppService(driver);
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}
	@Test(priority = 1)
	public void navigateToBoxApp()throws Throwable {
		responseFromPage =  boxAppService.enableBackend();
		skip();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Content");
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openBrandNode();
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode(Constants.SITECORE_AUTOMATION_SITE);
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Home");
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Media");
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Data");
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Dictionary");
		log();
		Thread.sleep(500);
		responseFromPage =  boxAppService.openAnyNode("Settings");
		log();
		responseFromPage=boxAppService.navigateToAppsInNewTab("https://www.youtube.com/");
//		responseFromPage=boxAppService.navigateToApps(Constants.BOX_APP_URL);
//		log();
		}
	//@Parameters({"emailAddress","password"})
	//@Test(priority = 2)
	public void loginCreate(String emailAddress, String password)throws Throwable {		
		responseFromPage=boxAppService.verifyTitle("Box | Login");
		log();
		responseFromPage=boxAppService.enterDetails(emailAddress,"Email Id",boxAppService.getByWithKey("Email Id"));
		log();
		responseFromPage=boxAppService.clickButton("Next",boxAppService.getByWithKey("Next"));
		log();
		responseFromPage=boxAppService.enterDetails(password,"Password",boxAppService.getByWithKey("Password"));
		log();
		responseFromPage=boxAppService.clickButton("Login",boxAppService.getByWithKey("Login"));
		log();
		Thread.sleep(500);
		responseFromPage=boxAppService.clickButton("Login",boxAppService.getByWithKey("Login"));
		log();
		}
	//@Test(priority = 3)
	public void createFolder()throws Throwable {
		responseFromPage=boxAppService.verifyTitle("All Files | Powered by Box");
		log();
		responseFromPage=boxAppService.clickButton("New",boxAppService.getByWithKey("New"));
		log();
		responseFromPage=boxAppService.clickButton("Create Folder",boxAppService.getByWithKey("Create Folder"));
		log();
		responseFromPage=boxAppService.enterDetails(uniqueName(),"Folder Name",boxAppService.getByWithKey("Folder Name"));
		log();
		responseFromPage=boxAppService.clickButton("Create",boxAppService.getByWithKey("Create"));
		log();
		responseFromPage=boxAppService.isInvisible("Success message");
		log();
		responseFromPage=boxAppService.getFolderId();
		log();
		Thread.sleep(2000);
		}
	//@Test(priority = 4)
	public void logOutCreate()throws Throwable {
		responseFromPage=boxAppService.browseBackWithoutUrl();
		log();
		Thread.sleep(2000);
		responseFromPage=boxAppService.browseBackWithoutUrl();
		log();
//		Thread.sleep(2000);
//		responseFromPage=boxAppService.browseBackWithoutUrl();
//		log();
		responseFromPage=boxAppService.clickButton("Profile",boxAppService.getByWithKey("Profile"));
		log();
		Thread.sleep(1000);
		responseFromPage=boxAppService.clickButton("LogOut",boxAppService.getByWithKey("LogOut"));
		log();
		Thread.sleep(1000);
		}
	//@Parameters({"emailAddress","password"})
	//@Test(priority = 5)
	public void loginDelete(String emailAddress, String password)throws Throwable {		
		responseFromPage=boxAppService.verifyTitle("Box | Login");
		log();
		responseFromPage=boxAppService.enterDetails(emailAddress,"Email Id",boxAppService.getByWithKey("Email Id"));
		log();
		responseFromPage=boxAppService.clickButton("Next",boxAppService.getByWithKey("Next"));
		log();
		Thread.sleep(500);
		responseFromPage=boxAppService.clickButton("Next",boxAppService.getByWithKey("Next"));
		log();
		responseFromPage=boxAppService.enterDetails(password,"Password",boxAppService.getByWithKey("Password"));
		log();
		responseFromPage=boxAppService.clickButton("Login",boxAppService.getByWithKey("Login"));
		log();
		responseFromPage=boxAppService.clickButton("Login",boxAppService.getByWithKey("Login"));
		log();
		}
	//@Test(priority = 6)
	public void deleteFolder()throws Throwable {
		responseFromPage=boxAppService.clickButton("Select",boxAppService.getByWithKey("Select"));
		log();
		Thread.sleep(1000);
		responseFromPage=boxAppService.selectFolder();
		log();
		responseFromPage=boxAppService.clickButton("MoreOptions",boxAppService.getByWithKey("MoreOptions"));
		log();
		responseFromPage=boxAppService.clickButton("Trash",boxAppService.getByWithKey("Trash"));
		log();
		responseFromPage=boxAppService.clickButton("Ok",boxAppService.getByWithKey("Ok"));
		log();
		responseFromPage=boxAppService.isInvisible("Delete message");
		log();
		Thread.sleep(2000);
		}
	//@Test(priority = 7)
	public void logOutDelete()throws Throwable {
		responseFromPage=boxAppService.browseBackWithoutUrl();
		log();
		Thread.sleep(2000);
		responseFromPage=boxAppService.browseBackWithoutUrl();
		log();
		Thread.sleep(2000);
		responseFromPage=boxAppService.browseBackWithoutUrl();
		log();
		responseFromPage=boxAppService.clickButton("Profile",boxAppService.getByWithKey("Profile"));
		log();
		Thread.sleep(1000);
		responseFromPage=boxAppService.clickButton("LogOut",boxAppService.getByWithKey("LogOut"));
		log();
		Thread.sleep(1000);
		}
	public static String uniqueName() {
		long val = (long)((1-Math.random())*1000);
		return "Folder_"+Long.toString(val);
	}
	public void log() {
		assertTrue(responseFromPage.isTrue(),responseFromPage.getMessage());
		log = logExtent(log,responseFromPage.getMessage());
	}
	public void skip() {
		if (!responseFromPage.isTrue()) {
			log = logExtent(log,responseFromPage.getMessage());
			throw new SkipException("Skipping tests - "+responseFromPage.getMessage());
		}
		else {
			assertTrue(responseFromPage.isTrue(),responseFromPage.getMessage());
			log = logExtent(log,responseFromPage.getMessage());
		}
	}
}
