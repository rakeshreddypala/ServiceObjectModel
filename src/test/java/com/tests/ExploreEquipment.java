package com.tests;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.services.ExploreEquipmentService;
import com.utils.Constants;

public class ExploreEquipment extends TestTemplate {
	 ExploreEquipmentService  exploreEquipmentService;
		
	@BeforeClass
	@Parameters({"browser","brandName"})
	public void specifications(String browser, String brandName,ITestContext context)throws Throwable {
		getDriver(browser, context.getSuite().getXmlSuite().getParallel().toString(), context.getName(),1);
		exploreEquipmentService = new ExploreEquipmentService(driver);
		exploreEquipmentService.setBrandName(brandName);
		exploreEquipmentService.getConfiguration(Constants.CONFIGURATION_FILE_PATH_EXPLORE_EQUIPMENT,
				  Constants.CONFIGURATION_SHEET_EXPLOREEQUIPMENT,
				  ExploreEquipmentService.class,exploreEquipmentService);
		exploreEquipmentService.getByLocators(Constants.CONFIGURATION_FILE_PATH_EXPLORE_EQUIPMENT,
			      Constants.BYLOCATORS_SHEET_EXPLOREEQUIPMENT,
			      ExploreEquipmentService.class,exploreEquipmentService);
		
		
	}
	@BeforeMethod
	public void refreshLog() {
		log="";	
	}

	@Test(priority = 1)
	public void exploreEquipmentTestCases()throws Throwable {
		responseFromPage =  exploreEquipmentService.checkForApplicableBrands("12345");
		skip();
		responseFromPage =  exploreEquipmentService.navigateToFrontEnd();
		log();
		responseFromPage =  exploreEquipmentService.exploreEquipment();
		log();		
		} 
	
	@AfterClass
	public void closeAll(ITestContext context) throws Throwable{
		quitBrowserSafely();
	}	

}
