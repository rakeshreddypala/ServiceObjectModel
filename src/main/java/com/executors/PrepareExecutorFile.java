package com.executors;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import com.data.ExcelAccess;
import com.utils.Constants;

public class PrepareExecutorFile {
	private static List<String> classesCaseCE = new ArrayList<>();
	private static List<String> classesCaseIH = new ArrayList<>();
	private static List<String> classesSteyr = new ArrayList<>();
	private static List<String> classesNewHolland = new ArrayList<>();
	private static List<String> classesNewHollandConstruction = new ArrayList<>();
	private static String browserCaseCE;
	private static String browserCaseIH;
	private static String browserSteyr;
	private static String browserNewHolland;
	private static String browserNewHollandConstruction;
	private static String brandNameCaseCE;
	private static String brandNameCaseIH;
	private static String brandNameSteyr;
	private static String brandNameNewHolland;
	private static String brandNameNewHollandConstruction;
	private static String executionType;
	private static TestNG testNg;
	private static List<XmlSuite> xmlSuitesList;
	private static XmlSuite xmlSuite;
	private static XmlTest xmlTestCaseCE;
	private static XmlTest xmlTestCaseIH;
	private static XmlTest xmlTestSteyr;
	private static XmlTest xmlTestNewHolland;
	private static XmlTest xmlTestNewHollandConstruction;
	private static HashMap<String,String> testngParams;
	private static final String 
	brandHeading = "Brand:",
	browserHeading = " Browser:";
			


	
public static void prepareXml() throws Exception {		
	getBrandNames();
	getBrowsers(Constants.EXECUTOR_FILE_PATH, Constants.EXECUTOR_SHEET_COMPONENTS);
	getExecutionType(Constants.EXECUTOR_FILE_PATH, Constants.EXECUTOR_SHEET_COMPONENTS);	
//  Set Suite
	xmlSuite = new XmlSuite();
	xmlSuite.setName(Constants.REPORT_SUITE_NAME+"_"+executionType+"_"+Constants.MODE_OF_EXECUTION);
	xmlSuite.addListener("com.listeners.TestListener");
	if (executionType.equals("parallel")) {
		xmlSuite.setParallel(XmlSuite.ParallelMode.TESTS);
		xmlSuite.setThreadCount(5);
		xmlSuite.setDataProviderThreadCount(5);
	}
//  Get nominated classes	
	getExecutionConfiguration(Constants.EXECUTOR_FILE_PATH,Constants.EXECUTOR_SHEET_COMPONENTS);
//	Set Classes to tests
	setXmlTests();
//  prepare xml file	
	FileWriter fileWriter;
		try {
			fileWriter = new FileWriter(new File("MasterFile.xml"));
			fileWriter.write(xmlSuite.toXml());
			fileWriter.flush();
			fileWriter.close();			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	//run the file	
	run();	
	}
private static void getExecutionConfiguration(String path,String sheet) throws Exception{	
	LinkedHashMap<String,String> configVariablesCaseCE = new LinkedHashMap<>();
	LinkedHashMap<String,String> configVariablesCaseIH = new LinkedHashMap<>();
	LinkedHashMap<String,String> configVariablesSteyr = new LinkedHashMap<>();
	LinkedHashMap<String,String> configVariablesNewHolland = new LinkedHashMap<>();
	LinkedHashMap<String,String> configVariablesNewHollandConstruction = new LinkedHashMap<>();

	ExcelAccess xlutil=new ExcelAccess(path);
	int totalrows=xlutil.getRowCount(sheet);	
	for(int i=2;i<=totalrows;i++) { //1
		configVariablesCaseCE.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 1));
		configVariablesCaseIH.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 2));
		configVariablesSteyr.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 3));
		configVariablesNewHolland.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 4));
		configVariablesNewHollandConstruction.put(xlutil.getCellData(sheet, i, 0),xlutil.getCellData(sheet, i, 5));
	}
	classesCaseCE = getNominatedClasses(configVariablesCaseCE);
	classesCaseIH = getNominatedClasses(configVariablesCaseIH);
	classesSteyr = getNominatedClasses(configVariablesSteyr);
	classesNewHolland  = getNominatedClasses(configVariablesNewHolland);
	classesNewHollandConstruction = getNominatedClasses(configVariablesNewHollandConstruction);
}
private static List<String> getNominatedClasses(LinkedHashMap<String,String> map){
	List<String> nominatedClasses = new ArrayList<>();
	for(Map.Entry<String, String> e : map.entrySet())
	    if("Yes".equals(e.getValue()))
	        nominatedClasses.add(e.getKey());
	return nominatedClasses;
}
private static void getBrandNames() {
	brandNameCaseCE = Constants.BRANDNAME_CASE_CE;
	brandNameCaseIH = Constants.BRANDNAME_CASE_IH;
	brandNameSteyr = Constants.BRANDNAME_STEYR;
	brandNameNewHolland = Constants.BRANDNAME_NEW_HOLLAND;
	brandNameNewHollandConstruction = Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION;
}
private static void getBrowsers(String path, String  sheet) throws Exception{
	ExcelAccess xlutil=new ExcelAccess(path);
	browserCaseCE = xlutil.getCellData(sheet, 1, 1);
	browserCaseIH = xlutil.getCellData(sheet, 1, 2);
	browserSteyr = xlutil.getCellData(sheet, 1, 3);
	browserNewHolland = xlutil.getCellData(sheet, 1, 4);
	browserNewHollandConstruction = xlutil.getCellData(sheet, 1, 5);
}
private static void getExecutionType(String path, String  sheet) throws Exception{
	ExcelAccess xlutil=new ExcelAccess(path);
	executionType =  xlutil.getCellData(sheet, 1, 6);
}
private static void setXmlTests() {

	if(classesCaseCE.size()!=0) {
	xmlTestCaseCE = new XmlTest(xmlSuite);
	xmlTestCaseCE.setName(brandHeading+brandNameCaseCE+browserHeading+browserCaseCE);
	xmlTestCaseCE.setPreserveOrder(true);
    testngParams = new HashMap<String,String> ();
    testngParams.put("browser", browserCaseCE); 
    testngParams.put("brandName",brandNameCaseCE); 
    xmlTestCaseCE.setParameters(testngParams);
    xmlTestCaseCE.setParallel(XmlSuite.ParallelMode.NONE);
    xmlTestCaseCE.setClasses(setXmlClasses(classesCaseCE));
	}
	if(classesCaseIH.size()!=0) {
	xmlTestCaseIH = new XmlTest(xmlSuite);
	xmlTestCaseIH.setName(brandHeading+brandNameCaseIH+browserHeading+browserCaseIH);
	xmlTestCaseIH.setPreserveOrder(true);
    testngParams = new HashMap<String,String> ();
    testngParams.put("browser", browserCaseIH); 
    testngParams.put("brandName",brandNameCaseIH); 
    xmlTestCaseIH.setParameters(testngParams);
    xmlTestCaseIH.setParallel(XmlSuite.ParallelMode.NONE);
    xmlTestCaseIH.setClasses(setXmlClasses(classesCaseIH));
	}
	if(classesSteyr.size()!=0) {
	xmlTestSteyr = new XmlTest(xmlSuite);
	xmlTestSteyr.setName(brandHeading+brandNameSteyr+browserHeading+browserSteyr);
	xmlTestSteyr.setPreserveOrder(true);
    testngParams = new HashMap<String,String> ();
    testngParams.put("browser", browserSteyr); 
    testngParams.put("brandName",brandNameSteyr); 
    xmlTestSteyr.setParameters(testngParams);
    xmlTestSteyr.setParallel(XmlSuite.ParallelMode.NONE);
    xmlTestSteyr.setClasses(setXmlClasses(classesSteyr));
	}
	if(classesNewHolland.size()!=0) {
	xmlTestNewHolland = new XmlTest(xmlSuite);
	xmlTestNewHolland.setName(brandHeading+brandNameNewHolland+browserHeading+browserNewHolland);
	xmlTestNewHolland.setPreserveOrder(true);
    testngParams = new HashMap<String,String> ();
    testngParams.put("browser", browserNewHolland); 
    testngParams.put("brandName",brandNameNewHolland); 
    xmlTestNewHolland.setParameters(testngParams);
    xmlTestNewHolland.setParallel(XmlSuite.ParallelMode.NONE);
    xmlTestNewHolland.setClasses(setXmlClasses(classesNewHolland));
	}
	if(classesNewHollandConstruction.size()!=0) {
	xmlTestNewHollandConstruction = new XmlTest(xmlSuite);
	xmlTestNewHollandConstruction.setName(brandHeading+brandNameNewHollandConstruction+browserHeading+browserNewHollandConstruction);
	xmlTestNewHollandConstruction.setPreserveOrder(true);
	testngParams = new HashMap<String,String> ();
    testngParams.put("browser", browserNewHollandConstruction); 
    testngParams.put("brandName",brandNameNewHollandConstruction); 
    xmlTestNewHollandConstruction.setParameters(testngParams);
    xmlTestNewHollandConstruction.setParallel(XmlSuite.ParallelMode.NONE);
    xmlTestNewHollandConstruction.setClasses(setXmlClasses(classesNewHollandConstruction));
	}
	
}

private static List<XmlClass> setXmlClasses(List<String> keys) {
	List<XmlClass> xmlClassList = new ArrayList<XmlClass>();
	for(int i=0; i<keys.size(); i++) {
		xmlClassList.add(new XmlClass("com.tests."+keys.get(i)));		
	}		
	return xmlClassList;
}
private static void run() {
	testNg = new TestNG();
    xmlSuitesList = new ArrayList<XmlSuite>();
    xmlSuitesList.add(xmlSuite);
	testNg.setXmlSuites(xmlSuitesList);
	testNg.run();
}
}
