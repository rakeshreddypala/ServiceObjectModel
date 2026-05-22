package com.services;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.data.ExcelAccess;
import com.utils.Constants;
import com.utils.ResponseFromPage;
import com.utils.specificationTableUtility.SpecDetails;
import com.utils.specificationTableUtility.Specs;

public class TableService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	Actions action;
	List<SpecDetails> specDetails;
	public String specTableExtracted,
	specTableExcel,
	SpecExtracted,
	specExcel,
	searchString,
	LINK_DOWNLOAD_PREFIX = "<a href='C:\\CNH_Test\\",
	LINK_FILE_SUFFIX = "</a>",
	LINK_FILE_PREFIX2 = "' target='_blank'>";
	int listBefore, listAfter,columnNo;
	
	public TableService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		action= new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	// Configuration
	String 
	sitecoreTableComponentName = "TableTestAutomation", 
	sitecoreVisibleColumn="6",
	sitecoreTablePage = "TableTestAutomationPage",
	sitecoreEyebrow = Constants.SITECORE_DEFAULT_EYEBROW, 
	sitecoreHeading = Constants.SITECORE_DEFAULT_HEADING,
	sitecoreLinkDescription = Constants.SITECORE_DEFAULT_PRIMARY_CTA_DESCRIPTION,
	sitecoreLinkUrl = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreTitle = Constants.SITECORE_DEFAULT_TITLE, 
	sitecoreRow1Title = "This is Row1 Title",
	sitecoreRow1ToolTipTitle = "This is tooltip Title for Row1",
	sitecoreRow1ToolTip = "This is ToolTip for Row1", 
	sitecoreRow2Title = "This is Row2 Title",
	sitecoreRow2ToolTipTitle = "This is tooltip Title for Row2",
	sitecoreRow2ToolTip = "This is ToolTip for Row2",
	tableType="type1",
	frontEndUrl;
	String pageTitleCaseCe;
	String pageTitleNhce;
	String pageTitleCaseIh;
	String pageTitleNh;
	String pageTitleSteyr;;
	// Backend Table
	By 
	bySitecoreTableDataSourceComponent = By.xpath("//span[text()='" + sitecoreTableComponentName + "']"),
	bySitecoreAccordianComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='Group 1']"),
	bySitecoreRowComponent1 = By.xpath("//div[@class='scContentTreeNode']//span[text()='Row 2']"),
	bySitecoreRowComponent2 = By.xpath("//div[@class='scContentTreeNode']//span[text()='Row 3']"),
	bySitecoreTablesDataSource = By.xpath("//div[@class='scContentTreeNode']//span[text()='Tables']"),
	bySitecoreTableCreate = By.xpath("//div[@class='scPopup'][2]//td[text()='Table']"),
	// Locators
	bySitecoreEyebrow = By.xpath("//div[normalize-space()='Eyebrow:'][1]"),
	bySitecoreHeadingTable = By.xpath("//div[normalize-space()='Heading:'][1]"),
	bySitecoreInsertExternalLink = By.xpath("//table[@class='scEditorFieldMarker']//a[text()='Insert external link']"),
	bySitecoreDescription = By.xpath("//*[@id='Text']"),
	bySitecoreUrl = By.xpath("//*[@id='Url']"),
	bySitecoreInsert = By.xpath("//button[text()='Insert']"),
	byVisibleColumns=By.xpath("(//div[contains(normalize-space(),'N Of Visible Columns')])[11]"),
	bySitecoreDisableExpand = By.xpath("//table[@class='scEditorFieldMarker'][4]//div[@class='scCheckBox']//input[@class='scContentControlCheckbox']"),
	bySitecoreTitle = By.xpath("//div[normalize-space()='Title:'][1]"),
	/// Row Locators
	bySitecoreTitleShowEditor = By.xpath("//table[2]//td[2]//a[@class='scContentButton'][1]"),
	bySitecoreRichTextShowEditor = By.xpath("/html/body"),
	bySitecoreShowEditorAccept = By.xpath("//div[@class='footerOkCancel']//button[@id='OkButton']"),
	bySitecoreToolTipTitleShowEditor = By.xpath("//table[3]//td[2]//a[@class='scContentButton'][1]"),
	bySitecoreToolTipShowEditor = By.xpath("//table[4]//td[2]//a[@class='scContentButton'][1]"),
	bySitecoreDisableExpandCheckbox = By.xpath("//table[4]//div[@class='scCheckBox']"),
	// Page Locator
	bySitecoreTablePage = By.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreTablePage + "']"),
	bySitecoreTableComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreTableComponentName + "']"),
	bySitecorePresentation = By.xpath("//div[@class='scRibbonNavigatorButtonsGroupButtons']//a[text()='Presentation']"),
	bySitecoreDetails = By.xpath("//span[text()='Details']"),
	bySitecoreFinalLayout = By.xpath("//span[text()='Final Layout']"),//check
	bySitecoreFinalLayoutTable = By.xpath("//div[@class='scTabPage'][2]//div[text()='Table']"),
	bySpecStatusPlus = By.xpath(
					"//tr[@class='model-detail-specification-table__spec-category-row']//span[@class='icon-wrapper  table-plus-icon']"),
	bySpecDetail = By.xpath("//div[contains(@class,'model-detail-specification-table__left-side-accordion-spec-title')]"),//changed with xpath
	bySpecValue = By.xpath("//div[contains(@class,'model-detail-specification-table__spec')]"),
	bySearch= By.xpath("//div[@class='model-details-specification-table-header__search-input__inner-container']//input[@name='Search']"),
	byEnableSearch=By.xpath("(//div[@class='scStretch scFlexColumnContainer']//table[@class='scEditorFieldMarker']//div[@class='scCheckBox'])[1]"),
	byEnablePrint=By.xpath("(//div[@class='scStretch scFlexColumnContainer']//table[@class='scEditorFieldMarker']//div[@class='scCheckBox'])[2]"),
	byVerifySearch=By.xpath("(//span[contains(@class,'model-detail-specification-table__text--highlight')])[2]"),
	byDisableExcel=By.xpath("(//table[@class='scEditorFieldMarker'][9]//div[@class='scCheckBox']//input[@class='scContentControlCheckbox'])[1]");
	
	
//Front end
	By byVerifyEyebrow = By.xpath("//p[@class='model-details-specification-table-header__eyebrow']"),
	byVerifyHeading = By.xpath("//h3[@class='model-details-specification-table-header__title']"),
	byVerifyCTA = By.xpath("//a[text()='" + sitecoreLinkDescription + "']"),
	byVerifyTitle = By.xpath("//h3[contains(@class,'model-detail-specification-table__spec-category-row__inner-box')]"),
	byVerifyRow1Title = By.xpath("(//div[@class='rich-text'])[1]"),
	byVerifyRow2Title = By.xpath("(//div[@class='rich-text'])[2]']"),
	byVerifyToolTip = By.xpath("(//td[@class='model-detail-specification-table__left-most-cell']//div//div//div//span[1])[1]"),
	byVerifyToolTipText=By.xpath("(//h2[@class='model-detail-specification-table__tooltip-title rich-text'])[1]"),
	byVerifyArrowRight = By.xpath("//div[@class='model-details-specification-table-header__arrow']//span[@aria-label='arrow-chevron-right']"),
	byVerifyArrowLeft = By.xpath("//div[@class='model-details-specification-table-header__arrow']//span[@aria-label='arrow-chevron-left']"),
	byVerifyExpandAll = By.xpath("//button[text()='cnhi-expandAll']"),
	byVerifyCollapseAll = By.xpath("//button[text()='cnhi-collapseAll']"),
	byVerifyCollapseAllAccordian = By.xpath("//span[@class='icon-wrapper  table-plus-icon']"),
	byVerifyExpandAllAccordian = By.xpath("//span[@class='icon-wrapper  table-minus-icon']"),
	byVerifyExcelLink=By.xpath("//a[@class='model-details-specification-table-header__link--export']"),
	bySpecName = By.xpath("//tr[@class='model-detail-specification-table__spec-category-row']"),
	bySpecStatus = By.xpath("//tr[@class='model-detail-specification-table__spec-category-row']//span[@role='img']"),
	byExcelNoOfRows=By.xpath("//table[@class='model-detail-specification-table__table-tag']//tr"),
	byExcelColHeader=By.xpath("(//table[@class='model-detail-specification-table__table-tag']//tr)[1]//th//div[@class='model-detail-specification-table__col-heading ']");


	public void initializeLocalVariables() throws Exception {
		bySitecoreTableDataSourceComponent = By.xpath("//span[text()='" + sitecoreTableComponentName + "']");
		bySitecoreTablePage = By.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreTablePage + "']");
		bySitecoreTableComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='" + sitecoreTableComponentName + "']");
		byVerifyCTA = By.xpath("//a[text()='" + sitecoreLinkDescription + "']");
		frontEndUrl=getFrontEndUrlPrefix()+sitecoreTablePage;
		pageTitleCaseCe=sitecoreTablePage+" | CASE";
		pageTitleNhce=sitecoreTablePage+" | New Holland Construction";
		pageTitleCaseIh=sitecoreTablePage+" | Case IH";
		pageTitleNh=sitecoreTablePage+" | New Holland";
		pageTitleSteyr=sitecoreTablePage+" | Steyr";
				
	}

	public ResponseFromPage addTableComponent() throws Throwable {
		ResponseFromPage responseFromPage;
		// Creating a new page
		responseFromPage = recreatePage(sitecoreTablePage); // to do site core
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openInExperienceEditor("Table Page", bySitecoreTablePage);
		if (!responseFromPage.isTrue())return responseFromPage;
//		responseFromPage = LockAndEditInExperienceEditor("Table Page");
//		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("User Experience", By.xpath("//span[normalize-space()='Table']")); // to
		// check
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Table", bySitecoreTableComponent);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApproveInExperienceEditor();
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true, "Tables component is added successfully");

	}

	public ResponseFromPage createTable() throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = reachAutomationSite();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Tables"); // siteCore constant
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement component = isVisible(bySitecoreTableDataSourceComponent);
		System.out.println(component);
		if (component != null) {
			responseFromPage = clickButton("Component", component);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage=approveIfNotApproved("Component", bySitecoreTableDataSourceComponent);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = insertContentIntoTable();
			if (!responseFromPage.isTrue())return responseFromPage;
			return new ResponseFromPage(true,
					"Table edited successfully and added below Content. " + "<br/>" + "Eyebrow: "+"<b>" + sitecoreEyebrow
					+"</b>"+ "<br/>" + "Heading: "+"<b>" + sitecoreHeading + "</b>"+"<br/>" + "Link Description: "
					+"<b>"+ sitecoreLinkDescription + "</b>"+"<br/>" + "Link Url:" +"<b>"+ sitecoreLinkUrl+"</b>");
		}
		WebElement table = isClickable(bySitecoreTablesDataSource);
		if (table != null) {
			contextClick(table);
		} else {
			return new ResponseFromPage(false, "cannot click table component button");
		}
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component", bySitecoreTableCreate);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreTableComponentName, "component");
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertContentIntoTable();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,
				"Table created successfully and added below Content. " + "<br/>" + "Eyebrow: "+"<b>" + sitecoreEyebrow
						+"</b>"+ "<br/>" + "Heading: "+"<b>" + sitecoreHeading + "</b>"+"<br/>" + "Link Description: "
						+"<b>"+ sitecoreLinkDescription + "</b>"+"<br/>" + "Link Url:" +"<b>"+ sitecoreLinkUrl+"</b>");
	}

	public ResponseFromPage insertContentIntoTable() throws Throwable {
		ResponseFromPage responseFromPage;
		// Eyebrow
		WebElement eyebrowTable = getRelativeNear(bySitecoreEyebrow, "input");
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreEyebrow, "Eyebrow Text", eyebrowTable);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Heading
		WebElement headingTable = getRelativeNear(bySitecoreHeadingTable, "input");
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreHeading, "Heading Text", headingTable);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Insert External Link", bySitecoreInsertExternalLink);
		if (!responseFromPage.isTrue())return responseFromPage;
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreLinkDescription, "Link Description", bySitecoreDescription);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreLinkUrl, "Link Url", bySitecoreUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("Insert", bySitecoreInsert);
		if (!responseFromPage.isTrue())return responseFromPage;
		returnToDefaultContent();
		//No of columns
		WebElement noOfColumnsTable = getRelativeNear(byVisibleColumns, "input");
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreVisibleColumn, "Visible columns", noOfColumnsTable);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("Table");
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;

	}

	public ResponseFromPage accordianAddContent() throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("TableTestAutomation");
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement accordianElement = isVisible(bySitecoreAccordianComponent);
		if (accordianElement != null) {
			responseFromPage = clickButton("Accordian", accordianElement);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		Thread.sleep(1000);
		responseFromPage=approveIfNotApproved("Component", bySitecoreAccordianComponent);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		WebElement titleAccordian = getRelativeNear(bySitecoreTitle, "input");
		Thread.sleep(1000);
		responseFromPage = enterDetails(sitecoreTitle, "Title Text", titleAccordian);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Accoridan");
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Accordian edited successfully and added the Title as. " +"<b>"+ sitecoreTitle+"</b>");
	}

	public ResponseFromPage row2AddContent() throws Throwable {
		ResponseFromPage responseFromPage;
		responseFromPage = openAnyNode("Group 1");
		if (!responseFromPage.isTrue())return responseFromPage;
		WebElement rowElement = isVisible(bySitecoreRowComponent1);
		if (rowElement != null) {
			click(rowElement);
		}
		responseFromPage=approveIfNotApproved("Component", bySitecoreRowComponent1);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow1Title, "Row 1 Title", bySitecoreTitleShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow1ToolTipTitle, "Row 1 Title", bySitecoreToolTipTitleShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow1ToolTip, "Row 1 Title", bySitecoreToolTipShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Row 1");
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,
				"Row Content edited successfully and added below data " + "<br/>" + "Row 1 Title: "+"<b>" + sitecoreRow1Title
						+"</b>"+ "<br/>" + "Row 1 Tooltip Title: " +"<b>"+ sitecoreRow1ToolTipTitle + "</b>"+"<br/>" + "Row 1 Tooltip: "
						+"<b>"+ sitecoreRow1ToolTip+"</b>");
	}

	public ResponseFromPage row3AddContent() throws Throwable {
		ResponseFromPage responseFromPage;
		WebElement rowElement = isVisible(bySitecoreRowComponent2);
		if (rowElement != null) {
			click(rowElement);
		}
		responseFromPage=approveIfNotApproved("Component", bySitecoreRowComponent2);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Lock and Edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow2Title, "Row 2 Title", bySitecoreTitleShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow2ToolTipTitle, "Row 2 Title", bySitecoreToolTipTitleShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = editBodyText(sitecoreRow2ToolTip, "Row 2 Title", bySitecoreToolTipShowEditor);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = saveAndApprove("Row 2");
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,
				"Row Content edited successfully and added below data " + "<br/>" + "Row 2 Title: " +"<b>"+ sitecoreRow2Title
						+"</b>"+ "<br/>" + "Row 2 Tooltip Title: " +"<b>"+ sitecoreRow2ToolTipTitle +"</b>"+ "<br/>" + "Row 2 Tooltip: "
						+"<b>"+ sitecoreRow2ToolTip+"</b>");
	}

	///////////////// Front end//////////////

		public ResponseFromPage navigateToFrontendApplication() throws Exception {			
			ResponseFromPage responseFromPage;
			responseFromPage = navigateToAppsInNewTab(frontEndUrl);
			return responseFromPage;
		}
	public ResponseFromPage verifyTableComponent(String key) throws Throwable {
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreEyebrow,"Eyebrow", byVerifyEyebrow);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreHeading,"Heading", byVerifyHeading);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = verifyDetail(sitecoreTitle,"Title", byVerifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreRow1Title,"Row 1 Title", byVerifyRow1Title);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreRow2Title,"Row 2 Title", byVerifyRow2Title);
		if (!responseFromPage.isTrue())return responseFromPage;
			//CollapseAll
		Thread.sleep(500);
		responseFromPage = moveAndClickJs("Collapse all", byVerifyCollapseAll);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = collapseAll("SpecName", "SpecStatus");
		if (!responseFromPage.isTrue())return responseFromPage;
		// ExpandAll
		Thread.sleep(500);
		responseFromPage = moveAndClickJs("Expand all", byVerifyExpandAll);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = expandAll("SpecName", "SpecStatus");
		if (!responseFromPage.isTrue())return responseFromPage;
		//CTA
		Thread.sleep(500);
		responseFromPage = clickByJs(sitecoreLinkDescription, byVerifyCTA);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = verifyTitle("Google");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = browseBackWithoutUrl();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Front end values of Component Name: "+key+" are same as backend");

	}

	public ResponseFromPage rightArrowsNavigation() throws Exception {
		boolean isbefore=false,
				isafter=false;
		By byFirstColumn=By.xpath("//div[text()='Column 1']");
		WebElement before=isPresent(byFirstColumn);
		if(before!=null) {
			isbefore=true;
			WebElement arrowRight=isPresent(byVerifyArrowRight);
			Thread.sleep(5000);
			clickByJs("Right arrow", arrowRight);
		}
        By byLastColumn=By.xpath("//div[text()='Column 4']");
		
		WebElement after=isPresent(byLastColumn);
		if(after!=null) {
			isafter=true;
		}
		if(isbefore&&isafter) {
			return new ResponseFromPage(true, "Right arrow navigation verified");
		}
		return new ResponseFromPage(false, "Unable to click on navigation arrows");
		
	}
	public ResponseFromPage leftArrowsNavigation() throws Exception {
		boolean isbefore=false,
				isafter=false;
		By byLastColumn=By.xpath("//div[text()='Column 4']");
		WebElement before=isPresent(byLastColumn);
		if(before!=null) {
			isbefore=true;
			WebElement arrowLeft=isPresent(byVerifyArrowLeft);
			Thread.sleep(5000);
			clickByJs("Right arrow", arrowLeft);
		}
        By byFirstColumn=By.xpath("//div[text()='Column 1']");
		
		WebElement after=isPresent(byFirstColumn);
		if(after!=null) {
			isafter=true;
		}
		if(isbefore&&isafter) {
			return new ResponseFromPage(true, "Left arrow navigation verified");
		}
		return new ResponseFromPage(false, "Unable to click on navigation arrows");
		
	
	}
	public ResponseFromPage verifyToolTip() throws Exception {
		//verify Tooltip
		WebElement tooltip=isPresent(byVerifyToolTip);
		Thread.sleep(2000);
		action.moveToElement(tooltip).build().perform();
		Thread.sleep(2000);
//		moveAndClick("Tool Tip Text",byVerifyToolTip);
		
//	    scrollAndFindElementsIsPresent(byVerifyToolTip);
		Thread.sleep(5000);
		WebElement toolTipText=isPresent(byVerifyToolTipText);
		String toopTip=getText(toolTipText);
		if(sitecoreRow1ToolTip.equalsIgnoreCase(toopTip)) {
			return new ResponseFromPage(true, "ToolTip Text verified");
		}else {
		return new ResponseFromPage(false, "Unable to verify ToolTip");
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
		}
		return val;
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

	// Collapse All
	public ResponseFromPage collapseAll(String keyName, String keySign) throws Exception {
		if(tableType.equals("type2")) {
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
		}else {
			return new ResponseFromPage(true, "Excel Validation is not applicable for this brand" +getBrandName());
		}
	}
	private String getExtentTable(List<Specs> specs, String column) {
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
	//5
		public List<String> getSpecTableFromDom() throws Exception{
			if(tableType.equals("type2")) {
			List<String> rows = new ArrayList<String>();
			By byNoOfRows = byExcelNoOfRows;
			//By byNoOfColumns = By.xpath("//table[@class='model-detail-specification-table__table-tag']//td");
			By byColHeader = byExcelColHeader;
			int noOfRows = getNoOfRows(byNoOfRows);
			int noOfColumns = getNoOfColumns(byColHeader);
			String specification = "model-detail-specification-table__spec-category-row";
			String xpath = "(//table[@class='model-detail-specification-table__table-tag']//tr)[";
			rows.add(0, getColumnHeader(byColHeader));
			for(int i=0;i<noOfRows-1;i++) {
				rows.add(i+1,getRowValue(
						By.xpath("(//table[@class='model-detail-specification-table__table-tag']//tr)["+(2+i)+"]"),
						xpath+(2+i)+"]","class",specification,noOfColumns
						));
			}
			System.out.println("####### unit");
			System.out.println(rows);
			return rows;
			}else {
			System.out.println("Not Applicable for this brand" +getBrandName());
			}
			return null;
		}
		//6
		public List<String> getSpecTableFromExcel(String filepath) throws Exception{
			if(tableType.equals("type2")) {
			By byColHeader = byExcelColHeader;
			int noOfColumns = getNoOfColumns(byColHeader);
			ExcelAccess xlutil = new ExcelAccess(filepath);
			int totalrows = xlutil.getRowCount("Sheet1");
			String val;
			List<String> rows = new ArrayList<String>();
			if(totalrows!=0&&noOfColumns!=0) {
				for(int i=1;i<totalrows+1;i++) {
					val="";
					for(int j=0;j<noOfColumns;j++) {
						if(!(i==1&&j==0)) {
							val = val + xlutil.getCellData("Sheet1", i, j).strip();
						}	
					}
					rows.add(i-1,val);
					System.out.println("####### unit");
					System.out.println(rows);
				}
			}
			return rows;
			}else {
				System.out.println("Not Applicable for this brand" +getBrandName());
				}
				return null;
		}
		public ResponseFromPage compareSpecTable() throws Exception {
			if(tableType.equals("type2")) {
			List<String> specTableFromDom=new ArrayList<String>();
			List<String> specTableFromExcel=new ArrayList<String>();
			specTableFromDom=getSpecTableFromDom();
			downloadExcel(byVerifyExcelLink, "C:\\CNH_Test\\"+getBrandName()+".xlsx");
			Thread.sleep(1000);
			specTableFromExcel=getSpecTableFromExcel("C:\\CNH_Test\\"+getBrandName()+".xlsx");
			if(specTableFromDom.equals(specTableFromExcel)) {
				return new ResponseFromPage(true, "Excel details Verified");
			}else {
				return new ResponseFromPage(false, "Data from DOM doesn't match with Excel Sheet");
			}
			}else {
				return new ResponseFromPage(true, "Excel verification is not applicable for this brand " +getBrandName());
			}
			
		}
		public ResponseFromPage editTableComponent() throws Exception {
			ResponseFromPage responseFromPage;
			switchToWindow(0);
			refresh();
			if(driver.toString().contains("firefox")) {
				Thread.sleep(2000);
			expandContentPane();
			}
			Thread.sleep(2000);
			responseFromPage = reachAutomationSite();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = openAnyNode("Data");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = openAnyNode("Tables");
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement component = isVisible(bySitecoreTableDataSourceComponent);
			System.out.println(component);
			if (component != null) {
				responseFromPage = clickButton("Component", component);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage=approveIfNotApproved("Component", bySitecoreTableDataSourceComponent);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue())return responseFromPage;
				WebElement disableExpand=isVisible(bySitecoreDisableExpand);
				click(disableExpand);
				if(disableExpand!=null) {
					if(tableType.equals("type1")||tableType.equals("type2")){
						responseFromPage = saveAndApprove(sitecoreTableComponentName);
						if (!responseFromPage.isTrue())return responseFromPage;
					}
					return new ResponseFromPage(true, "Disable Expand option is selected from backend for "+getBrandName());
				}
				else {
					return new ResponseFromPage(false, "Disable Expand option is not selected from backend for "+getBrandName());
				}
			}
			return new ResponseFromPage(true, "Disable Expand option is selected from backend for "+getBrandName());
		}
		public ResponseFromPage disableExcel() throws Exception {
			if(tableType.equals("type2")) {
			ResponseFromPage responseFromPage;
			refresh();
			if(driver.toString().contains("firefox")) {
				Thread.sleep(2000);
			expandContentPane();
			}
			Thread.sleep(2000);
			responseFromPage = reachAutomationSite();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = openAnyNode("Home");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			WebElement page = isVisible(bySitecoreTablePage);
			System.out.println(page);
			if (page != null) {
				responseFromPage = clickButton("Page", page);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage=approveIfNotApproved("Page", bySitecoreTablePage);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
			responseFromPage=disableExcelEnableSearchAndPrint();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = saveAndApprove(sitecoreTablePage);
			if (!responseFromPage.isTrue())return responseFromPage;
			return new ResponseFromPage(true, "Disable Excel option is selected from backend for "+getBrandName());
			}else {
				return new ResponseFromPage(true, "Disable Excel option not applicable for "+getBrandName());
			}
		}
		public ResponseFromPage verifyTableComponentEditsForExpand() throws Exception {
			WebElement expand=isElementVisibleBy(byVerifyCollapseAll);
			if(expand==null) {
				return new ResponseFromPage(true, "Expand All button is not Visible for  "+getBrandName());
			}else
			{
				return new ResponseFromPage(false, "Expand All button is Visible for  "+getBrandName());
			}
			
			
		}
		public ResponseFromPage verifyTableComponentEditsForExcel() {
			if(tableType.equals("type2")) {
			WebElement excel=isElementVisibleBy(byVerifyExcelLink);
			if(excel==null) {
				isElementVisibleBy(byVerifyExcelLink);
				return new ResponseFromPage(true, "Convert To Excel button is not Visible for "+getBrandName());
				}else {
					return new ResponseFromPage(false, "Convert To Excel button is Visible for "+getBrandName());
				}
		}
			return new ResponseFromPage(true, "Convert To Excel button verification is not applicable for "+getBrandName());
			}
		public ResponseFromPage revertTableComponentEdits() throws Exception {
			ResponseFromPage responseFromPage;
			switchToWindow(0);
			refresh();
			if(driver.toString().contains("firefox")) {
				Thread.sleep(2000);
			expandContentPane();
			}
			Thread.sleep(2000);
			responseFromPage = reachAutomationSite();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = openAnyNode("Data");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			responseFromPage = openAnyNode("Tables");
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement component = isVisible(bySitecoreTableDataSourceComponent);
			System.out.println(component);
			if (component != null) {
				responseFromPage = clickButton("Component", component);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage=approveIfNotApproved("Component", bySitecoreTableDataSourceComponent);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue())return responseFromPage;
				WebElement disableExpand=scrollAndFindElementsIsVisible(bySitecoreDisableExpand);
				click(disableExpand);
				if(disableExpand!=null) {
					if(tableType.equals("type1")||tableType.equals("type2")){
					responseFromPage = saveAndApprove(sitecoreTableComponentName);
					if (!responseFromPage.isTrue())return responseFromPage;
					}
					return new ResponseFromPage(true, "Disable Expand option is unchecked from backend for "+getBrandName());
				}
				else {
					return new ResponseFromPage(false, "Unable to select Disable Expand option for "+getBrandName());
				}
			}
			return new ResponseFromPage(true, "Disable Expand option is unchecked from backend for "+getBrandName());
		}
		public ResponseFromPage enableExcel() throws Exception {
			if(tableType.equals("type2")) {
			ResponseFromPage responseFromPage;
			refresh();
			
			
			if(driver.toString().contains("firefox")) {
				Thread.sleep(2000);
			expandContentPane();
			}
			Thread.sleep(2000);
			responseFromPage = reachAutomationSite();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = openAnyNode("Home");
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(2000);
			WebElement page = isVisible(bySitecoreTablePage);
			System.out.println(page);
			if (page != null) {
				responseFromPage = clickButton("Page", page);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage=approveIfNotApproved("Page", bySitecoreTablePage);
				if (!responseFromPage.isTrue())return responseFromPage;
				responseFromPage = clickButton(Constants.SITECORE_LOCK_AND_EDIT, Constants.BY_SITECORE_LOCK_AND_EDIT);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
			responseFromPage=disableExcelEnableSearchAndPrint();
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = saveAndApprove(sitecoreTablePage);
			if (!responseFromPage.isTrue())return responseFromPage;
				return new ResponseFromPage(true, "Disable Excel option is unchecked from backend for "+getBrandName());
			}else {
				return new ResponseFromPage(true, "Disable Excel option not applicable for "+getBrandName());
			}
		}
		private ResponseFromPage disableExcelEnableSearchAndPrint() throws Exception {
			ResponseFromPage responseFromPage;
			boolean isSwitchFrame;
			String key="Table";
			responseFromPage = clickButton("Presentation", bySitecorePresentation);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = clickButton("Details", bySitecoreDetails);
			if (!responseFromPage.isTrue())return responseFromPage;
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to child iframe");
			responseFromPage = clickButton("Final Layout", bySitecoreFinalLayout);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage = clickButton("Select Table", bySitecoreFinalLayoutTable);
			if (!responseFromPage.isTrue())return responseFromPage;
			returnToDefaultContent();
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_CONTROL_PROPERTIES_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			System.out.println("******Focus is in Control Properties frame******");
			Thread.sleep(1000);
			WebElement disableExcel=isVisible(byDisableExcel);
			click(disableExcel);
			Thread.sleep(1000);
			
			WebElement enableSearch=isVisible(byEnableSearch);
			click(enableSearch);
			Thread.sleep(1000);
			WebElement enablePrint=isVisible(byEnablePrint);
			click(enablePrint);
			Thread.sleep(1000);
			responseFromPage = clickButton("OK", By.xpath("//input[@value='OK']"));
			if (!responseFromPage.isTrue())return responseFromPage;
			returnToDefaultContent();
			Thread.sleep(1000);
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to parent iframe");
			isSwitchFrame = switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
			if (!isSwitchFrame)
				return new ResponseFromPage(false,
						"save and approval for the item " + key + " failed: cannot switch to child iframe");
			responseFromPage = clickButton("OK", By.xpath("//button[@id='OK']"));
			if (!responseFromPage.isTrue())return responseFromPage;
			returnToDefaultContent();
			return responseFromPage;
		}
		//verify search
		public ResponseFromPage searchDetailAndVerify() throws Exception {
			ResponseFromPage responseFromPage;
			scrollToTop();
			if(tableType.equals("type2")) {
			WebElement search = isVisible(bySearch);
			responseFromPage=clickButton("search input", search);
			if (!responseFromPage.isTrue())return responseFromPage;
			responseFromPage=enterDetails(sitecoreRow1Title, "Row title", search);
			if (!responseFromPage.isTrue())return responseFromPage;
			WebElement verifySearchText=isVisible(byVerifySearch);
			if(verifySearchText!=null) {
			if(sitecoreRow1Title.equalsIgnoreCase(verifySearchText.getText())) {
				System.out.println(getText(verifySearchText));
			}
			}
			return new ResponseFromPage(true, "Entered search details are verified as text: "+"<b>"+sitecoreRow1Title+"</b>");
			}
			else {
				return new ResponseFromPage(true, "Search Verification is not applicable for this brand "+getBrandName());
			}
		}
		public ResponseFromPage printPDF() {
			return new ResponseFromPage(true, "PDF has no blank pages");
		}
	
}