package com.listeners;

import static com.webDriver.GlobalDriverLegacy.qutitBrowser;

import java.io.File;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.IClassListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestClass;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.AnalysisStrategy;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Test;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.data.ExcelAccess;
import com.services.ServiceTemplate;
import com.utils.Constants;
import com.utils.ResponseFromPage;
import com.utils.StatusCounts;

public class TestListener  implements ITestListener,ISuiteListener,IClassListener  {
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	ExtentTest suiteTest;
	private static Map<String, ExtentTest> testMap = new HashMap<>();
	private static Map<String, ExtentTest> classMap = new HashMap<>();
	private static List<StatusCounts> statusCounts = new ArrayList<>();
	WebDriver d;
	
	public void onStart(ISuite suite) {
		if(Constants.KICK_OFF_USERS_ENABLE.equals("yes")) {
			kickOffAllUsers();
		}
		//signInGmail();
		configureReport();
		suiteTest= reports.createTest(suite.getXmlSuite().getName());
		}
	public void onStart(ITestContext context) {
		System.out.println("On start method invoked....." + context.getName());
		ExtentTest testNode;
		String testName= context.getName();
        if (testMap.containsKey(testName)) {
        	testNode = testMap.get(testName);
        } else {
        	testNode = suiteTest.createNode(renameTestName(testName));
            testMap.put(testName, testNode);
        }
		}
	public void onBeforeClass(ITestClass testClass) {
		System.out.println(testClass.getRealClass().getSimpleName());
		System.out.println("i am test name "+testClass.getXmlTest().getName());
		ExtentTest classNode;
		String className= testClass.getXmlTest().getName()+testClass.getRealClass().getSimpleName();
        if (classMap.containsKey(className)) {
        	classNode = classMap.get(className);
        } else {
        	classNode = testMap.get(testClass.getXmlTest().getName()).createNode(testClass.getRealClass().getSimpleName());
            classMap.put(className, classNode);
        }
	}
	public void onTestStart(ITestResult result) {

	}
	public void onTestSuccess(ITestResult result) {
		String message = " ";
		System.out.println("Name of the test method successfully excuted " + result.getName());
		ExtentTest methodNode;
		String methodName= result.getName();
		String testClassName= result.getTestContext().getName()+result.getTestClass().getRealClass().getSimpleName();
		methodNode= classMap.get(testClassName).createNode(methodName);
		try {
			message = (String) result.getTestClass().getRealClass().getField("log")
					.get(result.getInstance());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		methodNode.log(Status.PASS, message);
	}
	public void onTestFailure(ITestResult result) {
		WebDriver driver = null;
		String message = " ";
		String destPath = " ";
		String name = " ";
		ExtentTest methodNode;
		String methodName= result.getName();
		String testClassName= result.getTestContext().getName()+result.getTestClass().getRealClass().getSimpleName();
		methodNode= classMap.get(testClassName).createNode(methodName);
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Name of test method failed:" + result.getName());
		try {
			Date date = new Date();
			String timeStamp = date.toString().replace(":", "_").replace(" ", "_");
			name = result.getTestContext().getName().replace(":", "_").replace(" ", "_") + "_"+result.getName().replace(":", "_").replace(" ", "_") +"_"+ timeStamp;
			File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			destPath = System.getProperty("user.dir") + "/FailedTestsScreenshots/" + name + ".png";
			File destFile = new File(destPath);
			FileUtils.copyFile(srcFile, destFile);
		} catch (Exception e) {
			System.out.println("some exception in taking screenshot " + e.getMessage());
		}
		try {
			message = (String) result.getTestClass().getRealClass().getField("log")
					.get(result.getInstance());
		} catch (Exception e){
		System.out.println(e.getMessage());
		}
		String url = "no url";
		String link = "no link";
		try {
			url = driver.getCurrentUrl();
		} catch (Exception e) {
			System.out.println("url is null or link is null "+result.getName());
		}
		if(url!=null) {
			link = "<a href=\""+url+"\">"+url+"</a>";
		}
		else {
			link = "<a href=\""+"no url"+"\">"+url+"</a>";
		}
		String throwableMessage = result.getThrowable().toString();
		if(throwableMessage.contains("org.openqa.selenium.ElementClickInterceptedException: ")) {
			throwableMessage = "click intercept exception";
		}
		if(throwableMessage.contains("org.openqa.selenium.StaleElementReferenceException: ")) {
			throwableMessage = "stale element exception";
		}
		System.out.println("throwable is "+result.getThrowable());
		methodNode.log(Status.FAIL, message+"</br>"+link+"</br>"+throwableMessage,MediaEntityBuilder.createScreenCaptureFromPath(destPath, name).build());
	}
	public void onTestSkipped(ITestResult result) {
		String message = " ";
		System.out.println("Name of test method skipped " + result.getName());
		ExtentTest methodNode;
		String methodName= result.getName();
		String testClassName= result.getTestContext().getName()+result.getTestClass().getRealClass().getSimpleName();
		methodNode= classMap.get(testClassName).createNode(methodName);		
		try {
			message = (String) result.getTestClass().getRealClass().getField("log")
					.get(result.getInstance());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		methodNode.log(Status.SKIP, message);
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}
	public void onTestFailedWithTimeout(ITestResult result) {
		onTestFailure(result);
	}	
	public void onAfterClass(ITestClass testClass) {
		
	}
	public void onFinish(ITestContext context) {
		System.out.println("On Finished method invoked....."+ context.getName());
	}
	public void onFinish(ISuite suite) {
		getCounts();
		reports.flush();
		qutitBrowser();
		boolean isContains=false;
		String path = System.getProperty("user.dir") + "/ExtentListenerReportDemo.html";
		Date date = new Date();
		String timeStamp = date.toString().replace(":", "_").replace(" ", "_");
		String reportName= "ExtentReport.html";
		if(Constants.REPORT_TYPE.equals("history"))
			reportName="ExtentReport"+timeStamp+".html";
		try {
			List<String> allLines = Files.readAllLines(Paths.get(path));
			PrintWriter writer = new PrintWriter(reportName);
			for (String line : allLines) {
				isContains=false;
				if(line.contains("&middot;")) {
					isContains=true;
				}
				if(line.contains("container-fluid p-4 view dashboard-view")) {
					writer.println(line);				
					writer.println(prepareGraphs());
					writer.println(" </div>");
					writer.println("<script src=\"https://cdn.jsdelivr.net/gh/extent-framework/extent-github-cdn@c05cd28cde1617b9d0c05a831daff6cb97fd9fd5/spark/js/spark-script.js\"></script>\r\n"
							+ "<script type=\"text/javascript\"></script>\r\n"
							+ "</body>\r\n"
							+ "</html>");
					isContains=true;
					break;
				}
				if(isContains==false) {
					writer.println(line);
				}
			}
			writer.close();
			Thread.sleep(1000);
			Files.delete(Paths.get(path));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			updateSummaryReport();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		//signOutGmail();
		}
	public void configureReport() {
		htmlReporter = new ExtentSparkReporter("ExtentListenerReportDemo.html");
		htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
		htmlReporter.config().setTheme(Theme.STANDARD);
		reports = new ExtentReports();
		reports.setAnalysisStrategy(AnalysisStrategy.SUITE);
		reports.setSystemInfo("Name","CNH");
		reports.setSystemInfo("Environment","Test Environment");
		reports.setSystemInfo("OS","Windows11");
		reports.attachReporter(htmlReporter);
	}

	public static void getCounts() {
		Long pass,fail,skip,total;	
		for(Map.Entry<String, ExtentTest> e : testMap.entrySet()) {
			ExtentTest testNode = e.getValue();
			List<Test> tests = new ArrayList<>();
			tests =testNode.getModel().getChildren();
			if(tests!=null) {
				pass=0L;
				fail=0L;
				skip=0L;
				total=0L;
				for(int i=0; i<tests.size(); i++) {
					switch (tests.get(i).getStatus().toString()){
					case "Pass":
						pass++;
						break;
					case "Fail":
						fail++;
						break;
					case "Skip":
						skip++;
						break;	
					}
				}
				total = pass+fail+skip;
				System.out.println("pass "+pass+" fail "+fail+" skip "+skip+" total "+total);
				statusCounts.add(new StatusCounts(e.getKey(),pass,fail,skip,total));
			}
		}		
	}
	public static String prepareGraphs() {
		String firstLines = 
				  "<script src=\"https://cdn.canvasjs.com/canvasjs.min.js\"></script>\r\n"
				+ "<script type=\"text/javascript\">\r\n"
				+ "var title,total,pass,fail,skip;\r\n"
				+ "window.onload = function () {\r\n";
		String lastLines = 
				  "}\r\n"
				+ "</script>\r\n";
		String middleLines = 
				      "{title:{text: title},toolTip:{fontSize: 20,content:\"{name}: {y}\"},data:[{type:\"doughnut\", indexLabelFontSize: 20,\r\n"
				    + "			dataPoints:[\r\n"
				    + "				{ color: \"grey\",label: \"Total: \"+total,name:\"Total\", y: total  },\r\n"
				    + "				{ color: \"green\",label: \"Pass: \"+pass,name:\"Pass\", y: pass  },\r\n"
				    + "				{ color: \"red\",label: \"Fail: \"+fail,name:\"Fail\",y: fail  },\r\n"
				    + "				{ color: \"orange\",label: \"Skip: \"+skip,name:\"Skip\",  y: skip  }\r\n"
				    + "			]\r\n"
				    + "		}\r\n"
				    + "		]\r\n"
				    + "	});\r\n"
				    + "	chart.render();";
		String variableLines=" ";
		String variableLines2=" ";
		String constantLines = 
				"title = \"brandTitle\",pass = passCount,fail = failCount,skip = skipCount,total = totalCount;var chart = new CanvasJS.Chart(\"chartContainer\",";
		String constantLines2 ="<div id=\"chartContainer\" style=\"height: 300px; width: 100%;\"></div>";
		if (statusCounts!=null) {
			for(int i=0;i<statusCounts.size();i++) {
				variableLines = variableLines+constantLines
						.replace("brandTitle", statusCounts.get(i).getName())
						.replace("passCount", statusCounts.get(i).getPass().toString())
						.replace("failCount", statusCounts.get(i).getFail().toString())
						.replace("skipCount", statusCounts.get(i).getSkip().toString())
						.replace("totalCount", statusCounts.get(i).getTotal().toString())
						.replace("chartContainer", "chartContainer"+i)
						+"\r\n"+middleLines+"\r\n";
				variableLines2 = variableLines2+constantLines2
						.replace("chartContainer", "chartContainer"+i)+"\r\n";						
			}
			return firstLines+variableLines+lastLines+variableLines2;
		}
		else {
			return " ";
		}
		
	}
	public String renameTestName(String testName) {
		testName = testName.replace("Brand:", "<b>Brand:</b>");
		testName = testName.replace("Browser:", "<b>Browser:</b>");
		return testName;
	}
	public void kickOffAllUsers() {
		ResponseFromPage r;
		int kickOffUsersHoldLimit = Integer.parseInt(Constants.KICK_OFF_USERS_HOLD_LIMIT);
		int noOfUsersToBeKicked = Integer.parseInt(Constants.NO_OF_USERS_TO_BE_KICKED);
		int turns = 0;
		int maxTurns = noOfUsersToBeKicked;
		int noOfUsersInFirstTurn = 0;
		boolean noOfUsersNoted = false;
		 do{
			WebDriver driver;
			ChromeOptions chromeOptions = new ChromeOptions();
	        chromeOptions.addArguments("--headless=new");
			if(Constants.MODE_OF_EXECUTION.equals("devops")) {
				driver = new ChromeDriver(chromeOptions);
			}
			else {
				driver = new ChromeDriver();
			}		
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
	        ServiceTemplate st = new ServiceTemplate(driver); 
	        try {
				r=st.kickOffUsers();
				System.out.println(r.getMessage());
				if(!r.isTrue()) {
					driver.quit();
					break;
				}
				else {
					if(!noOfUsersNoted) {
						noOfUsersInFirstTurn = Integer.parseInt(r.getExtentMessage());
						noOfUsersNoted = true;
					}
					maxTurns = noOfUsersInFirstTurn-kickOffUsersHoldLimit>=noOfUsersToBeKicked?
							   noOfUsersToBeKicked:
							   noOfUsersInFirstTurn-kickOffUsersHoldLimit;
					System.out.println("noOfUsersInfristTurn "+noOfUsersInFirstTurn);
					System.out.println("max turns are "+maxTurns);
				}
			} catch (Exception e) {
				System.out.println("some exception when kicking off users");
				break;
			}
	        driver.quit();
	        turns++;
	        System.out.println("users out: "+ (turns));
		} 
		 while(turns<maxTurns); 
	}
	public void updateSummaryReport() throws Exception{
		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("MMMM dd, yyyy hh:mma");
		String timeStamp = format.format(date);
		Map<String,Integer> rowMap = new HashMap<String,Integer>();
		int rowNo = 0;
		String path = Constants.AUTOMATION_DOWNLOADS_PATH + "/SummaryReport.xlsx";
		ExcelAccess xlutil = new ExcelAccess(path);
		for(Map.Entry<String, ExtentTest> e : classMap.entrySet()) {
			ExtentTest classNode = e.getValue();
			String className = e.getKey();
			String browserName = " ";
			String brandName = " ";
			if (className!=null&&className.contains("Browser:")) {
				String [] valArr = className.split("Browser:");
				if(valArr.length!=0) {
					browserName = valArr[1];
					if(browserName.contains("chrome")) {
						className = browserName.split("chrome")[1];
						browserName = "chrome";
					}
					if(browserName.contains("edge")) {
						className = browserName.split("edge")[1];
						browserName = "edge";
					}
					if(browserName.contains("firefox")) {
						className = browserName.split("firefox")[1];
						browserName = "firefox";
					}
				}
				valArr = valArr[0].split("Brand:");
				if(valArr.length!=0){
					brandName = valArr[1];
				}
				System.out.println("className "+className);
				System.out.println("browserName "+browserName);
				System.out.println("brandName "+brandName);
				int colNo = getColNo(brandName.trim(), browserName.trim());
				System.out.println("colNo_A "+colNo);
				className = className.trim();
				if (rowMap.containsKey(className)) {
					rowNo = rowMap.get(className);
				}
				else {
					rowNo = getRowNo(className.trim());
				}
				System.out.println("rowNo "+rowNo);
				System.out.println("colNo "+colNo);
				xlutil.setCellData("Sheet1", rowNo, colNo, classNode.getStatus().toString());
				xlutil.setCellData("Sheet1", rowNo, colNo+1, timeStamp);
			}			
		}
//		try {
//			FileUtils.copyFile(new File(path),new File(System.getProperty("user.dir") +"/SummaryReport.xlsx"));
//		} catch (Exception e1) {
//			System.out.println("error in copying the file summary report "+e1.getMessage());
//		}
	}
	private int getColNo(String brandName, String browserName) {
		int 
		colNoForCaseCEChrome = 1,
		colNoForCaseCEEdge = 3,
		colNoForCaseCEFirefox = 5,
		colNoForCaseIHChrome = 7,
		colNoForCaseIHEdge = 9,
		colNoForCaseIHFirefox = 11,
		colNoForSteyrChrome = 13,
		colNoForSteyrEdge = 15,
		colNoForSteyrFirefox = 17,
		colNoForNHChrome = 19,
		colNoForNHEdge = 21,
		colNoForNHFirefox = 23,
		colNoForNHCEChrome = 25,
		colNoForNHCEEdge = 27,
		colNoForNHCEFirefox = 29,
		varColNoBrowser =0;
		switch(brandName) {
		case Constants.BRANDNAME_CASE_CE:
			switch(browserName) {
			case "chrome":
				varColNoBrowser = colNoForCaseCEChrome;
				break;
			case "edge":
				varColNoBrowser = colNoForCaseCEEdge;
				break;
			case "firefox":
				varColNoBrowser = colNoForCaseCEFirefox;
				break;	
			}
			break;
		case Constants.BRANDNAME_CASE_IH:
			switch(browserName) {
			case "chrome":
				varColNoBrowser = colNoForCaseIHChrome;
				break;
			case "edge":
				varColNoBrowser = colNoForCaseIHEdge;
				break;
			case "firefox":
				varColNoBrowser = colNoForCaseIHFirefox;
				break;	
			}
			break;
		case Constants.BRANDNAME_STEYR:
			switch(browserName) {
			case "chrome":
				varColNoBrowser = colNoForSteyrChrome;
				break;
			case "edge":
				varColNoBrowser = colNoForSteyrEdge;
				break;
			case "firefox":
				varColNoBrowser = colNoForSteyrFirefox;
				break;	
			}
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			switch(browserName) {
			case "chrome":
				varColNoBrowser = colNoForNHChrome;
				break;
			case "edge":
				varColNoBrowser = colNoForNHEdge;
				break;
			case "firefox":
				varColNoBrowser = colNoForNHFirefox;
				break;	
			}
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			switch(browserName) {
			case "chrome":
				varColNoBrowser = colNoForNHCEChrome;
				break;
			case "edge":
				varColNoBrowser = colNoForNHCEEdge;
				break;
			case "firefox":
				varColNoBrowser = colNoForNHCEFirefox;
				break;	
			}
			break;	
		}
		return varColNoBrowser;

	}
	private int getRowNo(String className) throws Exception{
		int rowNo = 0;
		String path = Constants.AUTOMATION_DOWNLOADS_PATH + "/SummaryReport.xlsx";
		String sheet = "Sheet1";
		ExcelAccess xlutil = new ExcelAccess(path);
		int totalrows=xlutil.getRowCount(sheet);
		for(int i=2;i<=totalrows;i++) {
			if(xlutil.getCellData(sheet, i, 0).toString().equals(className)) {
				rowNo=i;
				break;
			}	
		}
		return rowNo;
	}
//	private void signInGmail() {
//		ResponseFromPage r;
//		//WebDriver d;
//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--ignore-certificate-errors");
//		options.addArguments("--allow-insecure-localhost");
//		options.addArguments("--allow-running-insecure-content");
//		d = new ChromeDriver(options);
//		ServiceTemplate st;	
//		try {
//			st = new ServiceTemplate(d);
//			r=st.signInGamil();
//			System.out.println(r.getMessage());
//		} catch (Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
//	private void signOutGmail() {
//		ResponseFromPage r;
//		ServiceTemplate  st;
//		try {
//			st = new ServiceTemplate(d);
//			r=st.signOutGmail();
//			System.out.println(r.getMessage());
//		} catch (Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
}