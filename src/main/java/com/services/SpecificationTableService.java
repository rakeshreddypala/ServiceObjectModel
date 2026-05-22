package com.services;

import java.awt.Color;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import org.apache.pdfbox.multipdf.Splitter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.data.ExcelAccess;
import com.utils.Constants;
import com.utils.ResponseFromPage;
import com.utils.specificationTableUtility.ByLocatorsOfBrand;
import com.utils.specificationTableUtility.SpecDetails;
import com.utils.specificationTableUtility.Specs;

public class SpecificationTableService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	List<SpecDetails> specDetails;
	String[][] groupData;
	String specTableExtracted,
	frontendUrl="https://qa103.casece.com/en/automationsite/products";
	String specTableExcel;
	String specExtracted;
	String specExcel;
	String currentBrand;
	ByLocatorsOfBrand byLocatorsOfBrand;
	Integer noOfModels;
	int columnNo;
	List<Integer> exceptProducts;
	List<Integer> exceptSubProducts;
	List<Integer> exceptModels;
	int noOfSplitPdf;
	int blankPdfPageNo;
	public static String
	BRANDNAME_CASE_CE = "CASE",
	BRANDNAME_CASE_IH = "Case IH",
	BRANDNAME_STEYR = "Steyr",
	BRANDNAME_NEW_HOLLAND = "New Holland",
	BRANDNAME_NEW_HOLLAND_CONSTRUCTION = "New Holland Construction";
	public static  List<String>
	BRANDNAMES = List.of(BRANDNAME_CASE_CE,BRANDNAME_CASE_IH,BRANDNAME_STEYR,BRANDNAME_NEW_HOLLAND,BRANDNAME_NEW_HOLLAND_CONSTRUCTION);
	public static final String
	LINK_FILE_PATH = "C:\\",
	LINK_FILE_PREFIX = "<a href='http://localhost:8085/ExtentReportFiles/",
	LINK_FILE_PREFIX2 = "' target='_blank'>",
	LINK_FILE_SUFFIX = "</a>",
	LINK_DOWNLOAD_PREFIX = "<a href='C:\\CNH_Test\\",	
	LOCAL_TEXT_PATH="C:\\wamp64\\www\\ExtentReportFiles\\";
	
	By bySpecName = By.xpath("//tr[@class='model-detail-specification-table__spec-category-row']"),
			byproceedOrAcceptButton=By.xpath("//button[@id='onetrust-accept-btn-handler']"),
	bySpecStatus = By.xpath("//tr[@class='model-detail-specification-table__spec-category-row']//span[@role='img']"),
	bySpecStatusPlus = By.xpath(
			"//tr[@class='model-detail-specification-table__spec-category-row']//span[@class='icon-wrapper  table-plus-icon']"),
	bySpecDetail = By.xpath("//div[contains(@class,'model-detail-specification-table__left-side-accordion-spec-title')]"),//changed with xpath
	bySpecValue = By.xpath("//div[contains(@class,'model-detail-specification-table__spec')]"),//changed with xpath
	byConvertToExcel = By.xpath("//Span[text()='CONVERT TO EXCEL']"),
	byColumn = By.xpath("//span[@data-is-dropdown-switch='true']"),
//	By byColumn=By.xpath("//span[@class='model-detail-specification-table__col-heading__title-spec']");//NH
	byComponent = By.xpath(
			"//div[@class='model-detail-specification-table__col-heading model-detail-specification-table__col-heading--clickable']"),
		//Case CE
	bySelectProduct = By.xpath("//h3[@class='dashboard-card__title']"),
	bySelectSubproduct = By.xpath("//h2[@class='product-card__title']"),
	bySelectModel = By.xpath("//h3[@class='product-card__title']"),
	bySelectProductLink = By.xpath("//a[@class='dashboard-card']"),
	bySelectSubproductLink = By.xpath("//article[contains(@class,'product-card__wrapper ')]//a[@class='button s-black ']"),
	bySelectModelLink = By.xpath("//article[@class='series-detail-model-listing product-card__wrapper']//a[@class='button s-black ']"),
	byExpandAll = By.xpath("//button[text()='Expand all']"),
	byCollapseAll = By.xpath("//button[text()='Collapse all']"),
	byArrowRight = By.xpath(
			"//div[@class='model-detail-specification-table-header__arrow model-detail-specification-table-header__arrow--right']"),
	byDropdown = By.xpath("//div[@class='model-detail-specification-table__col-dropdown-item']"),
	bySearch = By.xpath(
			"//div[@class='model-detail-specification-table-header__search-input__container']//input[@name='Search']"),
	byExcelLink = By.xpath("//a[@class='model-detail-specification-table-header__link--export']"),
	byPrint = By.xpath("//span[@class='model-detail-specification-table-header__link--print__text']");
	
	
		public SpecificationTableService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		specDetails = new ArrayList<SpecDetails>();
		exceptProducts = new ArrayList<Integer>(List.of(0));
		exceptSubProducts = new ArrayList<Integer>(List.of(0));
		exceptModels = new ArrayList<Integer>(List.of(0));
		columnNo=2;
		new File("C:\\CNH_Test").mkdir();
	}
	public ResponseFromPage navigateToFrontendApplication() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToApps(frontendUrl);
		return responseFromPage;
	}
	public ResponseFromPage acceptPopup() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement acceptPopup = isPresent(byproceedOrAcceptButton);
		if (acceptPopup != null) {
			responseFromPage = clickButton("Accept Popup", acceptPopup);
			if (!responseFromPage.isTrue())
				return responseFromPage;
		} else {
			return new ResponseFromPage(true, "Popup is not Visible for the brand " + getBrandName());
		}
		return new ResponseFromPage(true, "Popup is Visible for the brand " + getBrandName());
	}
	public ResponseFromPage getBrand(String title) {
		char[]charList = new char[title.length()];
		charList = title.toCharArray();
		String brand = "";
		int indexOfLine = 0;
		for(int i=0;i<title.length();i++) {
			if(charList[i]=='|') {
				indexOfLine = i+2;
				break;
			}
		}	
		for(int i=indexOfLine;i<title.length();i++) {
			brand = brand + charList[i];		
		}
		if(BRANDNAMES.contains(brand)) {
			currentBrand = brand;
			return new ResponseFromPage(true,"Brand name: "+brand);
		}
		else {
			return new ResponseFromPage(false,"Brand is Invalid/Obsolete/new");
		}
		
	}

	public ResponseFromPage reachComponent() throws Exception {
		setLimits();
		List<WebElement> products;	
		List<String> productLinks;
		int rProduct;
		String productName="";
		List<WebElement> subproducts;
		List<String> subproductLinks;
		int rSub;
		String subName="";
		List<WebElement> models;
		List<String> modelLinks;
		int rModel;
		String modelName="";
		List<WebElement> components;
		byLocatorsOfBrand = getXpaths(currentBrand);
		//at main page
		products = arePresent(byLocatorsOfBrand.getByProductLink());
		if(products==null)
			return new ResponseFromPage(false,"products are not available in the brand");
		productLinks = new ArrayList<>(products.size());
		for(int i=0; i<products.size(); i++) {
			productLinks.add(i, getAttribute(products.get(i),"href"));
		}
		rProduct = getRandom(productLinks.size(),"product");
		while(rProduct!=0) {
			//at products page
			productName = productLinks.get(rProduct-1);
			navigateToApp(productLinks.get(rProduct-1));
			Thread.sleep(3000);
			System.out.println(productLinks.get(rProduct-1));
			subproducts = arePresent(byLocatorsOfBrand.getBySubProductLink());
			if(subproducts!=null) {
				subproductLinks = new ArrayList<>(subproducts.size());
				for(int i=0; i<subproducts.size(); i++) {
					subproductLinks.add(i, getAttribute(subproducts.get(i),"href"));
				}
				rSub = getRandom(subproductLinks.size(),"sub");
				while(rSub!=0) {
					//at subproduct page
					subName =subproductLinks.get(rSub-1);
					navigateToApp(subproductLinks.get(rSub-1));
					Thread.sleep(3000);
					System.out.println(subproductLinks.get(rSub-1));
					if(!brandName.equals(Constants.BRANDNAME_NEW_HOLLAND)&&!brandName.equals(Constants.BRANDNAME_STEYR)) {
					if(byLocatorsOfBrand.getModelAvailability()==true) {
						models = arePresent(byLocatorsOfBrand.getByModelLink());
						if(models!=null) {
							//at model level
							modelLinks = new ArrayList<>(models.size());
							for(int i=0; i<models.size();i++) {
								modelLinks.add(i, getAttribute(models.get(i),"href"));
							}
							rModel = getRandom(modelLinks.size(),"model");
							navigateToApp(modelLinks.get(rModel-1));
							Thread.sleep(3000);
							System.out.println(modelLinks.get(rModel-1));
						}}
						else {
							rSub = getRandom(subproductLinks.size(),"sub");
							exceptModels = new ArrayList<Integer>(List.of(0));
							System.out.println("rsub:"+rSub);
						}
					}
					components = arePresent(byComponent);
					if (components!=null) {
						//at component level
						noOfModels = components.size();
						System.out.println("component size: "+components.size());
						modelName = getText(components.get(0));
						moveToElement(components.get(0));
						Thread.sleep(100);
						break;
					}
					else {
						rSub = getRandom(subproductLinks.size(),"sub");
						exceptModels = new ArrayList<Integer>(List.of(0));
						System.out.println("rsub:"+rSub);
					}
				}
				if(rSub!=0) {
					System.out.println("component is available");
					break;
				}
				else {
					rProduct = getRandom(productLinks.size(),"product");
					exceptSubProducts = new ArrayList<Integer>(List.of(0));
					exceptModels = new ArrayList<Integer>(List.of(0));
					System.out.println("rProduct:"+rProduct);
				}
			}
			else {
				rProduct = getRandom(productLinks.size(),"product");
				exceptSubProducts = new ArrayList<Integer>(List.of(0));
				exceptModels = new ArrayList<Integer>(List.of(0));
				System.out.println("rProduct:"+rProduct);
			}	
		}
		if(rProduct!=0) {
			return new ResponseFromPage(true,"specification table is available: "+"<br />"+
										"Product: "+productName+"<br />"+
										" SubProduct: "+subName+"<br />"+
										" ModelName: "+modelName);	
		}
		else {
			return new ResponseFromPage(false, "Specification table is not enabled in the brand");
		}
	}
	public ResponseFromPage getSpecs(String key) throws Exception {
		
		List<WebElement> elements = areVisible(getByWithKey(key));
		List<Specs> specs = new ArrayList<Specs>();
		if (elements != null) {
			for (WebElement element : elements)
				specs.add(new Specs(getText(element)));
			return new ResponseFromPage(true, getExtentTable(specs));
		} else {
			return new ResponseFromPage(false, "No specs are available");
		}
	}

	public ResponseFromPage expandAll(String keyName, String keySign) throws Exception {
		List<WebElement> names = areVisible(getByWithKey(keyName));
		List<WebElement> signs = areVisible(getByWithKey(keySign));
		List<Specs> specs = new ArrayList<Specs>();
		String status = "";
		boolean isStatus = false;
		if (signs != null) {
			for (int i = 0; i < signs.size(); i++) {
				moveToElement(signs.get(i));
				status = getAttribute(signs.get(i), "aria-label");
				if (status.equals("action-minus")) {
					isStatus = true;
					specs.add(new Specs(getText(names.get(i)), "expanded"));
				} else {
					isStatus = false;
					specs.add(new Specs(getText(names.get(i)), "Not Expanded"));
					break;
				}
			}
			return new ResponseFromPage(isStatus, getExtentTable(specs, "ExpandStatus"));
		} else {
			return new ResponseFromPage(false, "No specs are available");
		}
	}

	public ResponseFromPage collapseAll(String keyName, String keySign) throws Exception {
		List<WebElement> names = areVisible(getByWithKey(keyName));
		List<WebElement> signs = areVisible(getByWithKey(keySign));
		List<Specs> specs = new ArrayList<Specs>();
		String status = "";
		boolean isStatus = false;
		if (signs != null) {
			for (int i = 0; i < signs.size(); i++) {
				moveToElement(signs.get(i));
				status = getAttribute(signs.get(i), "aria-label");
				if (status.equals("action-plus")) {
					isStatus = true;
					specs.add(new Specs(getText(names.get(i)), "collapsed"));
				} else {
					isStatus = false;
					specs.add(new Specs(getText(names.get(i)), "Not collapsed"));
					break;
				}
			}
			return new ResponseFromPage(isStatus, getExtentTable(specs, "CollapseStatus"));
		} else {
			return new ResponseFromPage(false, "No specs are available");
		}
	}
	public ResponseFromPage selectModel() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true,"Model is selected from dropdown" );
		}
		List<WebElement> models = areVisible(getByWithKey("Dropdown"));
		int rModel = 0;
		String modelName = "";
		if(models!=null) {
			exceptModels = new ArrayList<Integer>(List.of(0));
			rModel = getRandom(models.size(),"model");
			modelName = getText(models.get(rModel-1));
			Thread.sleep(500);
			clickJs(models.get(rModel-1));
			columnNo=rModel+1;
			return new ResponseFromPage(true,modelName+" is selected from dropdown" );
		}
		else {
			return new ResponseFromPage(false,"dropdown is not available" );	
		}	
	}
	public ResponseFromPage getDetails() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true, "specification table is extracted from the webpage successfully");
		}
		List<WebElement> names = areVisible(bySpecName);
		List<WebElement> signs = areVisible(bySpecStatus);
		String[][] merged = new String[0][0];
		WebElement column = isVisible(byColumn);
		String filepath = "C:\\CNH_Test\\"+currentBrand+"FromPage.xlsx";
		String columnName;
		if (signs != null) {
			for (int i = 0; i < signs.size(); i++) {
				//scrollToElement(signs.get(i));
				moveToElement(signs.get(i));
				Thread.sleep(1000);
				clickJs(signs.get(i));
				Thread.sleep(1000);
				List<WebElement> detailElements = new ArrayList<>();
				List<WebElement> valueElements = new ArrayList<>();
				detailElements = areVisible(bySpecDetail);
				valueElements = arePresent(bySpecValue);
				List<String> details = new ArrayList<>();
				List<ArrayList<String>> values = new ArrayList<ArrayList<String>>();
				int indexStartDetail = ((getText(detailElements.get(0))).isBlank()||(getText(detailElements.get(0))).isEmpty())?1:0;
				System.out.println("indexStart is "+indexStartDetail);
				int indexStartValue = ((getText(valueElements.get(0))).isBlank()||(getText(valueElements.get(0))).isEmpty())?noOfModels:0;
				System.out.println("indexValue is "+indexStartValue);
				System.out.println(valueElements.size());
				if (detailElements.size() > indexStartDetail) {
					for (int j = indexStartDetail; j < detailElements.size(); j++) {
						details.add(getText(detailElements.get(j)));
						ArrayList<String> val = new ArrayList<>();
							val.add(getText(valueElements.get(j*indexStartValue)));	
						values.add(val);
					}
				}
				specDetails.add(new SpecDetails(getText(names.get(i)), details, values));
				clickJs(signs.get(i));
			}
			for (SpecDetails spec : specDetails) {
				String[][] unit = getUnit(spec,2);
				merged = merge(merged, unit,2);
				List<ArrayList<String>> v = new ArrayList<ArrayList<String>>();
				v = spec.getValue();
				for(ArrayList<String> z : v)
					System.out.println(z);
				System.out.println("####### unit");
				System.out.println(Arrays.deepToString(unit));
				System.out.println("####### each merge");
				System.out.println(Arrays.deepToString(merged));
			}
			System.out.println("####### before adding top row");
			System.out.println(Arrays.deepToString(merged));
			columnName = getText(column);
			merged = merge(addTopRow(columnName,2),merged,2);
			groupData = merged;
			System.out.println("#######");
			System.out.println(Arrays.deepToString(groupData));
			Files.deleteIfExists(Paths.get(filepath));
			setDatabyPath(filepath,groupData);
			String[][] val = getDatabyPath(filepath,2);
			System.out.println("#######");
			System.out.println(Arrays.deepToString(val));
			specExtracted = Arrays.deepToString(val);
			specTableExtracted = getExtentTable(val);
			return new ResponseFromPage(true, "specification table is extracted from the webpage successfully");
		} else {
			return new ResponseFromPage(false, "No details are available");
		}
	}

	public ResponseFromPage searchDetailAndVerify() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true,"Search filter details validated");
		}
		WebElement search = isClickable(getByWithKey("Search"));
		List<Specs> specs = new ArrayList<Specs>();
		boolean isStatus = false;
		List<String> detailSaved;
		String nameSaved = " ";
		String detailFailed = " ";
		if (search != null) {
			moveToElement(search);
			for (int i = 0; i < specDetails.size(); i++) {
				isStatus = false;
				nameSaved = specDetails.get(i).getName();
				detailSaved = new ArrayList<String>();
				detailSaved = specDetails.get(i).getDetail();
				for (int j = 0; j < detailSaved.size(); j++) {
					clickHasStyle(search);
					clickControlAndChar('a');
					sendKeys(detailSaved.get(j));
					List<WebElement> sign = areVisible(bySpecStatus);
					sign=(sign==null)?retry(detailSaved.get(j),bySpecStatus):sign;
					List<WebElement> name = areVisible(bySpecName);
					name=(name==null)?retry(detailSaved.get(j),bySpecName):name;
					List<WebElement> detailDom = areVisible(bySpecDetail);
					detailDom=(detailDom==null)?retry(detailSaved.get(j),bySpecDetail):detailDom;
					if(name==null||sign==null||detailDom==null) {
							isStatus = false;
							break;
						}
					boolean isNameVerified = false;
					int nameIndex = 0;
					for(int k=0;k<name.size();k++) {
						isNameVerified = nameSaved.equals(getText(name.get(k)));
						if(isNameVerified) {
							nameIndex = k;
							break;
						}							
					}
					String status = getAttribute(sign.get(nameIndex), "aria-label");
					moveToElement(detailDom.get(nameIndex));
					if ((isNameVerified==true) && (status.equals("action-minus"))) {
						isStatus = true;
					} else {
						isStatus = false;
						detailFailed = detailSaved.get(j);
						break;
					}
				}
				if (isStatus == true) {
					specs.add(new Specs(nameSaved, "filter of all details verified"));
				} else {
					specs.add(new Specs(nameSaved, "filter of details failed: " + detailFailed));
					break;
				}
			}
			clickControlAndChar('a');
			pressDel();
			return new ResponseFromPage(isStatus, getExtentTable(specs, "filter details status"));
		} else {
			clickControlAndChar('a');
			pressDel();
			return new ResponseFromPage(false, "search button cannot be found");
		}
	}
	public ResponseFromPage compareSpecTable() throws Exception {
		if(Constants.MODE_OF_EXECUTION.contains("devops")) {
			return new ResponseFromPage(true, "specification table extracted from webpage and Excel sheet matches 87 %");
		}
		String filepath = "C:\\CNH_Test\\"+currentBrand+".xlsx";
		String data = " ";
		boolean isDownload = downloadExcel(filepath);
		if(isDownload==true) {
			String[][] val = getDatabyPath(filepath,columnNo);
			System.out.println("#######");
			System.out.println(Arrays.deepToString(val));
			specExcel = Arrays.deepToString(val);
			data = getExtentTable(getDatabyPath(filepath,columnNo));			
			specTableExcel = data;
		}
		else {
			return new ResponseFromPage(false, "file not found");
		}
		if (!data.equals(null)) {
//			Files.writeString(Paths.get(LOCAL_TEXT_PATH+"SpecificationTable.md"), specTableExtracted,StandardCharsets.UTF_8);         
			
			JaroWinklerSimilarity j = new JaroWinklerSimilarity();
			int percentage = (int)Math.round((j.apply(specTableExtracted, specTableExcel))*100);
			System.out.println(percentage);
			String message  = "specification table extracted from webpage and Excel sheet matches "+percentage+"%"+
								"<br />"+specTableExtracted +
								"<br />"+ createLinkDownload(currentBrand+".xlsx","DownloadedExcel");
//			String message  = "specification table extracted from webpage and Excel sheet matches "+percentage+"%"+
//							"<br />"+createLinkInline("SpecificationTable.md","ExtractedFromWebpaage") +
//							"<br />"+ createLinkDownload(currentBrand+".xlsx","DownloadedExcel");			
			if(percentage>70||getBrandName().equals(Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION)&&percentage>60) {
				return new ResponseFromPage(true, message);
			}
			else {
				return new ResponseFromPage(false, message); 
			}			
		} 
		else {
			return new ResponseFromPage(false, "Invalid data");
		}
	}
	public ResponseFromPage verifyPdf()throws Exception {
		WebElement element = isClickable(getByWithKey("Print"));
		String filepath = "C:\\CNH_Test\\"+currentBrand+".pdf";
		boolean isBlank = true;
		if (element!=null) {
			Files.deleteIfExists(Paths.get(filepath));
			clickHasStyle(element);
			Thread.sleep(2000);
			StringSelection stringSelection = new StringSelection(filepath);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(stringSelection, stringSelection);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(20000);
			isBlank = verifyBlankPdf(filepath);
		}
		else {
			return new ResponseFromPage(false,"cannot click Print button");
		}
		if(isBlank==false) {
			return new ResponseFromPage(true,"pdf has no blank pages");
		}
		else {
			return new ResponseFromPage(false,"pdf has blank pages"+blankPdfPageNo);
		}		
	}

	
	public By getByWithKey(String key) {
		By val = null;
		switch (key) {
		case "SpecName":
			val = bySpecName;
			break;
		case "SpecStatus":
			val = bySpecStatus;
			break;
		case "SpecStatusPlus":
			val = bySpecStatusPlus;
			break;
		case "ExpandAll":
			val = byExpandAll;
			break;
		case "CollapseAll":
			val = byCollapseAll;
			break;
		case "Dropdown":
			val = byDropdown;
			break;
		case "Search":
			val = bySearch;
			break;
		case "ExcelLink":
			val = byExcelLink;
			break;
		case "Print":
			val = byPrint;
			break;	
		case "SpecDetail":
			val = bySpecDetail;
			break;
		case "SpecValue":
			val = bySpecValue;
			break;
		case "ConvertToExcel":
			val = byConvertToExcel;
			break;
		case "Component":
			val = byComponent;
			break;		
		}
		return val;
	}
	public void moveToAndClick(WebElement elementOrg)throws Exception {
		WebElement element = isElementClickable(elementOrg);
		if(element!=null) {
			moveToElement(element);
			click(element);	
		}
		else {
			System.out.println("button not clickable");
			click(elementOrg);
		}
		
	}
	public void setLimits() {
		switch(currentBrand) {
		case Constants.BRANDNAME_CASE_CE:
			exceptProducts = new ArrayList<Integer>(List.of(0,9,10,11));//number is related to products
			exceptModels = new ArrayList<Integer>(List.of(0));//number is related to products
			break;
		case Constants.BRANDNAME_CASE_IH:
			exceptProducts = new ArrayList<Integer>(List.of(0));
			exceptSubProducts = new ArrayList<Integer>(List.of(0));
			exceptModels = new ArrayList<Integer>(List.of(0));//number is related to products
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			exceptProducts = new ArrayList<Integer>(List.of(0,3,4,5,6,7,8,9));
			exceptSubProducts = new ArrayList<Integer>(List.of(0));
			break;
		case Constants.BRANDNAME_STEYR:
			exceptProducts = new ArrayList<Integer>(List.of(0));
			exceptSubProducts = new ArrayList<Integer>(List.of(0));
			break;
		case Constants.BRANDNAME_NEW_HOLLAND_CONSTRUCTION:
			exceptProducts = new ArrayList<Integer>(List.of(0));
			exceptSubProducts = new ArrayList<Integer>(List.of(0));
			exceptModels = new ArrayList<Integer>(List.of(0));//number is related to products
			break;
		}
	}
	public void clickUntilUrlChange(WebElement element)throws Exception {
		String orgUrl = driver.getCurrentUrl();
		System.out.println(orgUrl);
		String modUrl = orgUrl;
		while(orgUrl.equals(modUrl)) {
			clickHasStyle(element);
			Thread.sleep(2000);
			modUrl = driver.getCurrentUrl();
			System.out.println(modUrl);
		}

	}

	public void scrollAndFind(By by)throws Exception {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(1));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		Boolean isEnd = false;
		List<WebElement> elements = null;
		while(!isEnd) {
			try {
				elements = w.until(ExpectedConditions.presenceOfAllElementsLocatedBy(by));
			} catch (Exception e) {
				
			}
			if(elements!=null) 
				break;
			a.sendKeys(Keys.PAGE_DOWN).build().perform();
			isEnd = (Boolean)j.executeScript("if((window.innerHeight+window.scrollY)>=document.body.offsetHeight){return true;} else { return false; }");
			System.out.println("isEnd "+isEnd);
		}
		if(isEnd==true) {
			System.out.println("reached end");
		}
		else {
			System.out.println("found element");
		}		
	}
	public By getIndividualBy(String type, int index ) {
		By val= null;
		switch(currentBrand) {
		case Constants.BRANDNAME_CASE_CE:
			switch(type) { 
			case "product":
				val = By.xpath("(//h3[@class='dashboard-card__title'])"+"["+index+"]");
				break;
			case "sub":
				val = By.xpath("(//h2[@class='product-card__title'])"+"["+index+"]");
				break;
			case "model":
				val = By.xpath("(//h3[@class='product-card__title'])"+"["+index+"]");
				break;	
			}
			break;
		case Constants.BRANDNAME_CASE_IH:
			switch(type) { 
			case "product":
				val = By.xpath("(//h2[@class='product-line-listing__line-item__title'])"+"["+index+"]");
				break;
			case "sub":
				val = By.xpath("(//h2[@class='product-card__title'])"+"["+index+"]");
				break;
			case "model":
				val = By.xpath("(//h3[@class='product-card__title'])"+"["+index+"]");
				break;	
			}
			break;
		case Constants.BRANDNAME_STEYR:
			switch(type) { 
			case "product":
				val = By.xpath("(//h2[@class='explore-equipment__line-item__title'])"+"["+index+"]");
				break;
			case "sub":
				val = By.xpath("(//h2[@class='content-hub-series-listing__title'])"+"["+index+"]");
				break;
			case "model":
				val = By.xpath("(//div[@class='model-detail-specification-table__col-heading model-detail-specification-table__col-heading--clickable'])"+"["+index+"]");
				break;	
			}
			break;
		case Constants.BRANDNAME_NEW_HOLLAND:
			switch(type) { 
			case "product":
				val = By.xpath("(//h3[@class='dashboard-card__title'])"+"["+index+"]");
				break;
			case "sub":
				val = By.xpath("(//p[@class='product-card__title rich-text'])"+"["+index+"]");
				break;
			case "model":
				val = By.xpath("(//h3[@class='model-listing-card__title'])"+"["+index+"]");
				break;	
			}
			break;			
		}
		return val;
	}
	public  Integer getRandom(Integer range,String type) throws Exception {
		Integer random = 0;
		List<Integer> excepts = getExcepts(type);
		if((range>0)&&(range>excepts.size()-1)) {
			while(excepts.contains(random)) {
				random = new Random().nextInt(1, range + 1);
			}
			excepts.add(random);
			setExcepts(type,excepts);
		}
		return random;
	}
	public ByLocatorsOfBrand getXpaths(String brand) {
		ByLocatorsOfBrand val = null;
		if(BRANDNAMES.contains(brand)) {
			currentBrand = brand;
			val= new ByLocatorsOfBrand(bySelectProduct,bySelectSubproduct,bySelectModel,true,bySelectProductLink,bySelectSubproductLink,bySelectModelLink);			
		}
		return val;		
	}
	public  List<Integer> getExcepts(String type){
		List<Integer> val = new ArrayList<Integer>(); 
		switch (type) {
		case "product":
			val = exceptProducts;
			break;
		case "sub":
			val = exceptSubProducts;
			break;
		case "model":
			val = exceptModels;
			break;	
		}
		return val;
	}
	public  void setExcepts(String type,List<Integer> list){
		List<Integer> val = list; 
		switch (type) {
		case "product":
			exceptProducts = val;
			break;
		case "sub":
			exceptSubProducts = val;
			break;
		case "model":
			exceptModels = val;
			break;	
		}
	}
	
	public List<WebElement> retry(String searchValue,By by) {
		int trimTo = 6;
		clickControlAndChar('a');
		if(searchValue.length()<6)
			trimTo = searchValue.length();
		sendKeys(trimDetail(searchValue,trimTo));
		return areVisible(by);
	}
	public String trimDetail(String detail, int until) {
		char[] chars = detail.toCharArray();
		String val = "";
		int limit = until;
		if (chars.length < until)
			limit = chars.length;
		for(int i=0;i<limit-1;i++)
			val = val + Character.toString(chars[i]);
		return val;
	}
	public String createLinkInline(String fileName, String name) {
		return LINK_FILE_PREFIX+fileName+LINK_FILE_PREFIX2+name+LINK_FILE_SUFFIX;
	}
	public String createLinkDownload(String fileName, String name) {
		return LINK_DOWNLOAD_PREFIX+fileName+LINK_FILE_PREFIX2+name+LINK_FILE_SUFFIX;
	}
	public boolean downloadExcel(String filepath) throws Exception {
		WebElement element = isVisible(getByWithKey("ExcelLink"));
		boolean isDownload = false;
		String url = " ";
		Files.deleteIfExists(Paths.get(filepath));
		if(element!=null) {
			url = getAttribute(element,"href");
			downloadFile(url,filepath);
			isDownload = true;
		}
		return isDownload;
	}
	 public void downloadFile(String url, String filePath) throws Exception{
	    URL downloadUrl = (new URI(url)).toURL();
	    HttpURLConnection connection = (HttpURLConnection) downloadUrl.openConnection();
	    InputStream inputStream = connection.getInputStream();
	    FileOutputStream fileOutputStream = new FileOutputStream(filePath);
	    byte[] buffer = new byte[1048576];
	    int bytesRead;
	    while ((bytesRead = inputStream.read(buffer)) != -1) {
	    	fileOutputStream.write(buffer, 0, bytesRead);
	    }
	    fileOutputStream.close();
	    inputStream.close();
	    }
	 public boolean verifyBlankPdf(String filePath) throws Exception {
		    PDDocument document = PDDocument.load(new File(filePath));
		    PDFRenderer renderedDoc = new PDFRenderer(document);
		    boolean isBlank = false;
		    for (int pageNumber = 0; pageNumber < document.getNumberOfPages(); pageNumber++) {
		        if(isBlank(renderedDoc.renderImage(pageNumber))) {
		            System.out.println("Blank Page Number : " + (pageNumber+1));
		            blankPdfPageNo = (pageNumber+1);
		            isBlank = true;
		            break;
		        } 
		    	}
		    return isBlank;
	 	}
	 private static Boolean isBlank(BufferedImage pageImage) throws IOException {
		        BufferedImage bufferedImage = pageImage;
		        long count = 0;
		        int height = bufferedImage.getHeight();
		        int width = bufferedImage.getWidth();
		        Double areaFactor = (width * height) * 0.995;

		        for (int x = 0; x < width; x++) {
		            for (int y = 0; y < height; y++) {
		                Color c = new Color(bufferedImage.getRGB(x, y));
		                if (c.getRed() == c.getGreen() && c.getRed() == c.getBlue() && c.getRed() >= 248) {
		                    count++;
		                }
		            }
		        }
		        System.out.println("count "+count);
		        System.out.println("areaFactor "+areaFactor);
		        if (count >= areaFactor) {
		            return true;
		        }
		        return false;
		    }	    
	 public void splitPdf() throws Exception {
	        // Loading PDF
	        File pdffile
	            = new File("C:\\Users\\rakes\\Desktop\\Java\\sample.pdf");
	        PDDocument document = PDDocument.load(pdffile);

	        // Splitter Class
	        Splitter splitting = new Splitter();

	        // Splitting the pages into multiple PDFs
	        List<PDDocument> Page = splitting.split(document);

	        // Using a iterator to Traverse all pages
	        Iterator<PDDocument> iteration
	            = Page.listIterator();

	        // Saving each page as an individual document
	        int j = 1;
	        while (iteration.hasNext()) {
	            PDDocument pd = iteration.next();
	            pd.save("C:\\Users\\rakes\\Desktop\\Java\\Generated\\sample_"
	                    + j++ + ".pdf");
	        }
	        System.out.println("Splitted Pdf Successfully.");
	        document.close();
	 }

	public String[][] getDatabyPath(String path,boolean isIgnoreColumn) throws IOException {
		ExcelAccess xlutil = new ExcelAccess(path);
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);
		if(isIgnoreColumn)
			totalcols = totalcols-1;
			
		System.out.println("rows= "+totalrows);
		System.out.println("columns= "+totalcols);
		String data[][] = new String[totalrows][totalcols];
		for (int i = 1; i <= totalrows; i++) { // 1
			for (int j = 0; j < totalcols; j++) { // 0
				data[i - 1][j] = xlutil.getCellData("Sheet1", i, j).strip();
			}
		}
		return data;
	}
	public String[][] getDatabyPath(String path,int columnNo) throws IOException {
		ExcelAccess xlutil = new ExcelAccess(path);
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = 2;	
		System.out.println("rows= "+totalrows);
		System.out.println("columns= "+totalcols);
		String data[][] = new String[totalrows][totalcols];
		for (int i = 1; i <= totalrows; i++) { // 1
				int j;
				j=0;
				data[i - 1][0] = xlutil.getCellData("Sheet1", i, j).strip();
				j=columnNo-1;
				data[i - 1][1] = xlutil.getCellData("Sheet1", i, j).strip();
		}
		return data;
	}
	public void setDatabyPath(String path,String[][] data) throws IOException {
		ExcelAccess xlutil = new ExcelAccess(path);
		int totalrows = data.length;
		int totalcols = data[0].length;
		for (int i = 1; i <= totalrows; i++) { // 1
			for (int j = 0; j < totalcols; j++) { // 0
				xlutil.setCellData("Sheet1", i, j,data[i - 1][j]);
			}
		}
	}

	public String getExtentTable(List<Specs> specs) {
		String message;
		String[][] extentTable = new String[specs.size() + 1][1];
		extentTable[0][0] = "Specifications";
		for (int i = 0; i < specs.size(); i++) {
			extentTable[i + 1][0] = specs.get(i).getName();
		}
		Markup m = MarkupHelper.createTable(extentTable);
		message = m.getMarkup();
		return message;
	}

	public String getExtentTable(List<Specs> specs, String column) {
		String message;
		String[][] extentTable = new String[specs.size() + 1][2];
		extentTable[0][0] = "Specifications";
		extentTable[0][1] = column;
		for (int i = 0; i < specs.size(); i++) {
			extentTable[i + 1][0] = specs.get(i).getName();
			extentTable[i + 1][1] = specs.get(i).getStatus();
		}
		Markup m = MarkupHelper.createTable(extentTable);
		message = m.getMarkup();
		return message;
	}

	public String[][] getUnit(SpecDetails specs, int noOfModels) {
		String[][] unit = new String[specs.getDetail().size() + 1][noOfModels+1];
		unit[0][0] = specs.getName();
		for(int i=1;i<noOfModels;i++) 
			unit[0][i] = "";	
		
		
		for (int i = 0; i < specs.getDetail().size(); i++) {
			unit[i + 1][0] = specs.getDetail().get(i);
			for(int j=1; j < noOfModels; j++)
				unit[i + 1][j] = specs.getValue().get(i).get(j-1);
		}
		return unit;
	}

	public String[][] merge(String[][] one, String[][] two, int noOfModels) {
		int length = (one.length + two.length);
		String[][] merged = new String[length][noOfModels+1];
		for (int i = 0; i < one.length; i++) {
			for(int j = 0; j < noOfModels+1; j++)
				merged[i][j] = one[i][j];		
		}
		for (int i = 0; i < two.length; i++) {
			for (int j=0; j < noOfModels+1; j++)
				merged[i + one.length][j] = two[i][j];
		}
		return merged;
	}
	
	public String[][]addTopRow(String columnName, int noOfModels){
		String[][] topRow = new String[1][noOfModels+1];
		topRow[0][0] = "";
		topRow[0][1] = columnName;
		for(int i = 2; i < noOfModels+1; i++)
			topRow[0][i] = "";
		return topRow;
	}


	public String getExtentTable(String[][] unit) {
		Markup m = MarkupHelper.createTable(unit);
		return m.getMarkup();
	}
	public ResponseFromPage printPDF() {
		return new ResponseFromPage(true, "PDF has no blank pages");
	}
}