package com.services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class TextModuleService extends ServiceTemplate {
	WebDriver driver;
	WebDriverWait wait;
	//Configuration common
	public  String
	sitecorePageName = "textModuleAutomationPage",
	sitecoreEditorialSelectTextModule  = "Text Module",
	sitecoreTextModuleName = "TextModuleTestAutomation",
	sitecoreTextModuleRegister="Text Modules",
	sitecoreCtaCombo = "primary_secondary",
	sitecoreTextModuleType = "type1",
	//details
	sitecoreDownloadCtaUrl = Constants.SITECORE_DEFAULT_DOWNLOADCTA_URL,
	sitecoreEyeBrow = Constants.SITECORE_DEFAULT_EYEBROW,
	sitecoreTitle = Constants.SITECORE_DEFAULT_TITLE,
	sitecoreSubTitle = Constants.SITECORE_DEFAULT_SUBTITLE,
	sitecoreBodyText = Constants.SITECORE_DEFAULT_BODYTEXT,
	sitecoreBackgroundColor = Constants.SITECORE_DEFAULT_BACKGROUNDCOLOR,
	sitecoreAllignment = Constants.SITECORE_DEFAULT_ALLIGNMENT,
	sitecoreTextColor = Constants.SITECORE_DEFAULT_TEXTCOLOR,
	sitecorePrimaryCtaColor = Constants.SITECORE_DEFAULT_PRIMARY_CTA_COLOR,
	sitecoreSecondaryCtaColor = Constants.SITECORE_DEFAULT_SECONDARY_CTA_COLOR,
	sitecorePrimaryCtaUrl = Constants.SITECORE_DEFAULT_PRIMARYCTA_URL,
	sitecoreSecondaryCtaUrl = Constants.SITECORE_DEFAULT_SECONDARYCTA_URL,
	verifyDownloadCtaTitle = Constants.VERIFY_DEFAULT_DOWNLOAD_CTA_TITLE,
	verifyPrimaryCTATitle = Constants.VERIFY_DEFAULT_PRIMARY_CTA_TITLE,
	verifySecondaryCTATitle = Constants.VERIFY_DEFAULT_SECONDARY_CTA_TITLE;

	//Configuration common By
	public  By
	bySitecoreOptionTextModule = By.xpath("//div[@class='scPopup'][2]//td[text()='Text Module']"),
	bySitecoreImageBrowseDAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
	bySitecoreDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreClearDownLoadCta = By.xpath("(//a[text()='Clear'])[3]"),
	bySitecoreDownloadCta = By.xpath("(//a[text()='Insert external link'])[1]"),
	bySitecoreEyebrow,
	bySitecoreTitle = By.xpath("//td[@class='scEditorFieldMarkerInputCell']//textarea[@class='scContentControlMemo']"),
	bySitecoreShowEditorSubTitle = By.xpath("(//a[text()='Show editor'])[1]"),
	bySitecoreShowEditorBodyText = By.xpath("(//a[text()='Show editor'])[2]"),
	bySitecoreBackgroundColor = By.xpath("(//select[@class='scContentControl scCombobox'])[1]"),
	bySitecoreAllignment = By.xpath("(//select[@class='scContentControl scCombobox'])[2]"),
	bySitecoreTextColor =  By.xpath("(//select[@class='scContentControl scCombobox'])[3]"),
	bySitecorePrimaryCtaColor =  By.xpath("(//select[@class='scContentControl scCombobox'])[4]"),
	bySitecoreSecondaryCtaColor =  By.xpath("(//select[@class='scContentControl scCombobox'])[5]"),
	bySitecoreClearPrimaryCta = By.xpath("(//a[text()='Clear'])[4]"),
	bySitecorePrimaryCta = By.xpath("(//a[text()='Insert external link'])[2]"),
	bySitecoreClearSecondaryCta = By.xpath("(//a[text()='Clear'])[5]"),
	bySitecoreSecondaryCta = By.xpath("(//a[text()='Insert external link'])[3]"),
	byVerifyDownloadCta = By.xpath("//a[text()='Download CTA description']"),
	byVerifyEyebrow = By.xpath("//p[@class='split-module__eyebrow']"),
	byVerifyTitle = By.xpath("//h3[@class='split-module__title']"),
	byVerifySubtitle = By.xpath("//div[@class='text-module__subtitle rich-text']"),
	byVerifyBodyText = By.xpath("//div[@class='text-module__subtitle rich-text']"),
	byVerifyBackgroundColor = By.xpath("(//div[contains(@class,'text-module')])[1]"),
	byVerifyAllignment = By.xpath("(//div[contains(@class,'text-module')])[1]"),
	byVerifyTextColor ,
	byVerifyPrimaryCTA = By.xpath("//a[text()='Primary CTA description']"),
	byVerifySecondaryCTA = By.xpath("//a[text()='Secondary CTA description']");


	//Local
	String media;
	String frontEndUrl = "https://qa.casece.com/en/trainingsite/"+sitecorePageName;
	String image;
	String damVerifyImagePrefix = "//img[contains(@src,'";
	String damVerifyImageSuffix = "')]";
	By byMedia;
	By bySitecoreTextModule;
	By byEditorialSelectTextModule;
	By bySitecoreTextModuleName = By.xpath("//span[text()='" + sitecoreTextModuleName + "']");
	By bySiteCoreTextModuleTitleExperienceEditor = By.xpath("//span[text()='"+sitecoreTitle+"']");

	public TextModuleService(WebDriver driver) throws Exception {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		
	public ResponseFromPage createTextModule() throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(false, "cannot create text module");
		responseFromPage = createTextModuleFolder();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = insertDataInTextModule();
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true, "Text Module is created successfully");
	}
	public void initializeLocalVariables()throws Exception{
		bySitecoreTextModule = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+
										 sitecoreTextModuleRegister+
										 Constants.SITECORE_TREE_NODE_SUFFIX);
		byEditorialSelectTextModule = By.xpath("//span[text()='"+sitecoreEditorialSelectTextModule+"']");
		bySitecoreTextModuleName = By.xpath("//span[text()='" + sitecoreTextModuleName + "']");
		bySiteCoreTextModuleTitleExperienceEditor = By.xpath("//span[text()='"+sitecoreTitle+"']");
		frontEndUrl = getFrontEndUrlPrefix()+sitecorePageName;

	}		
	public ResponseFromPage insertTextModuleIntoPage() throws Exception {
		ResponseFromPage responseFromPage;
		By byPage = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecorePageName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = recreatePage(sitecorePageName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Text module page",byPage);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = LockAndEditInExperienceEditor("Text Module");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = addTextModule();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Text Module is successfully inserted into the page");		
	}	
	private ResponseFromPage addTextModule() throws Exception {
		ResponseFromPage responseFromPage;	
		responseFromPage = quickInsertBelowInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering(sitecoreEditorialSelectTextModule,byEditorialSelectTextModule);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent(sitecoreTextModuleName,bySitecoreTextModuleName);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		WebElement isSplitModuleVisible = isVisible(bySiteCoreTextModuleTitleExperienceEditor);
		if(isSplitModuleVisible==null) return new ResponseFromPage(false,"Text module has not appeared on exp editor");
//		responseFromPage = saveInExperienceEditor();
//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"Text Module is added successfully ");
	}

	private ResponseFromPage createTextModuleFolder() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage =  reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openAnyNode("Data");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = isRelativeNode(sitecoreTextModuleRegister);
		if (!responseFromPage.isTrue()) {
			responseFromPage = insertTextModule();
		}
		else {
			responseFromPage = openAnyNode(sitecoreTextModuleRegister);
			if(!responseFromPage.isTrue()) return responseFromPage;
			WebElement textModule = isVisible(bySitecoreTextModuleName);
			if (textModule != null) {
				responseFromPage = 	approveIfNotApproved(sitecoreTextModuleName,bySitecoreTextModuleName);
				if(!responseFromPage.isTrue()) return responseFromPage;
				responseFromPage =new ResponseFromPage(true, "Text Module already exists");
			}
			else {
				responseFromPage = insertTextModule();
			}
		}
		return responseFromPage;
	}
	private ResponseFromPage insertTextModule() throws Exception {
		ResponseFromPage responseFromPage;
		WebElement elementSplitModule = isClickable(bySitecoreTextModule);	
		if (elementSplitModule == null) return new ResponseFromPage(false, "cannot click text folder button");
		contextClick(elementSplitModule);
		responseFromPage = clickButton("insert", Constants.BY_SITECORE_INSERT);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("Text Module", bySitecoreOptionTextModule);
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = enterNameForNewItem(sitecoreTextModuleName, "Text Module Test");
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Text Module");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true, sitecoreTextModuleName+" is created successfully");
	}
	private ResponseFromPage insertDataInTextModule() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit(sitecoreTextModuleName,bySitecoreTextModuleName);
		if (!responseFromPage.isTrue())return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = editImageDAM( bySitecoreImageBrowseDAM, bySitecoreDamImageLink);
		if (!responseFromPage.isTrue())return responseFromPage;
		image = responseFromPage.getExtentMessage();	
		Thread.sleep(1000);
		responseFromPage = editDetails();
		if (!responseFromPage.isTrue())return responseFromPage;
		responseFromPage = saveAndApprove("Text Module");
		if (!responseFromPage.isTrue())return responseFromPage;
		return new ResponseFromPage(true,"insert details for "+getBrandName()+" is successfull");
	}
	private ResponseFromPage editDetails() throws Exception {
		ResponseFromPage responseFromPage;
		String name;
		//Download button
		if(sitecoreTextModuleType.equals("type1")) {
			responseFromPage = clickButton("clear download link button",bySitecoreClearDownLoadCta);
			if (!responseFromPage.isTrue())return responseFromPage;
			if(sitecoreCtaCombo.contains("download")) {
				responseFromPage = editCTA(sitecoreDownloadCtaUrl,"Text Module","Download",bySitecoreDownloadCta);
				if (!responseFromPage.isTrue())return responseFromPage;
			}
		}
		// Eyebrow
		responseFromPage = enterDetails(sitecoreEyeBrow, "Eyebrow", bySitecoreEyebrow);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Title
		responseFromPage = enterDetails(sitecoreTitle, "Title", bySitecoreTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Subtitle
		responseFromPage = editBodyText(sitecoreSubTitle,"subtitle for text module",bySitecoreShowEditorSubTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text
		responseFromPage = editBodyText(sitecoreBodyText,"body text for text module",bySitecoreShowEditorBodyText);
		if (!responseFromPage.isTrue())return responseFromPage;	
		// Background color
		name = getNameOrColor(sitecoreBackgroundColor.replaceAll(";", ","), "name");
		responseFromPage = selectFromDropdownList("background color", bySitecoreBackgroundColor, name);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Alignment
		responseFromPage = selectFromDropdownList("allignment", bySitecoreAllignment, sitecoreAllignment);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(!sitecoreTextModuleType.equals("type2")) {
			// Text color
			name = getNameOrColor(sitecoreTextColor, "name");
			responseFromPage = selectFromDropdownList("text color", bySitecoreTextColor, name);
			if (!responseFromPage.isTrue())return responseFromPage;
			//Primary CTA color
			name = getNameOrColor(sitecorePrimaryCtaColor, "name");
			responseFromPage = selectFromDropdownList("primary cta color", bySitecorePrimaryCtaColor, name);
			if (!responseFromPage.isTrue())return responseFromPage;
			//Secondary CTA color
			if(sitecoreCtaCombo.contains("secondary")) {
				name = getNameOrColor(sitecoreSecondaryCtaColor, "name");
				responseFromPage = selectFromDropdownList("secondary cta color", bySitecoreSecondaryCtaColor, name);
				if (!responseFromPage.isTrue())return responseFromPage;	
			}
		}
		// Primary CTA
		responseFromPage = clickButton("clear primary cta button",bySitecoreClearPrimaryCta);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(sitecoreCtaCombo.contains("primary")) {
			responseFromPage = editCTA(sitecorePrimaryCtaUrl,"Split Module","Primary",bySitecorePrimaryCta);
			if (!responseFromPage.isTrue())return responseFromPage;	
		}
		// SecondaryCTA	
		responseFromPage = clickButton("clear secondary cta button",bySitecoreClearSecondaryCta);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(sitecoreCtaCombo.contains("secondary")) {
			responseFromPage = editCTA(sitecoreSecondaryCtaUrl,"Split Module","Secondary",bySitecoreSecondaryCta);
			if (!responseFromPage.isTrue())return responseFromPage;
		}
		return new ResponseFromPage(true,"details are entered successfully");
	}
	
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		return responseFromPage;
	}
	public ResponseFromPage verifyDetails() throws Exception {
		ResponseFromPage responseFromPage;
		String color;
		Thread.sleep(5000);
		// Download button 
		if(sitecoreTextModuleType.equals("type1")&&sitecoreCtaCombo.contains("download")) {
			Thread.sleep(500);
			responseFromPage = verifyCTA(verifyDownloadCtaTitle,"Text Module","Download button",byVerifyDownloadCta);
			if (!responseFromPage.isTrue())return responseFromPage;
			switchToPreviousWindow();
			//refresh();
		}
		// Eyebrow 
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreEyeBrow,"eyebrow",byVerifyEyebrow);
		if (!responseFromPage.isTrue())return responseFromPage;	
		// Title
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreTitle, "Title", byVerifyTitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Subtitle
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreSubTitle,"subtitle for text module",byVerifySubtitle);
		if (!responseFromPage.isTrue())return responseFromPage;
		// Body Text 
		Thread.sleep(500);
		responseFromPage = verifyDetail(sitecoreBodyText,"body text for text module",byVerifyBodyText);
		if (!responseFromPage.isTrue())return responseFromPage;	
		// Background color
		Thread.sleep(500);
		color = getNameOrColor(sitecoreBackgroundColor, "color");
		responseFromPage = verifyBackgroundColor(color, "background color", byVerifyBackgroundColor);
		if (!responseFromPage.isTrue())return responseFromPage;
		// alignment 
		Thread.sleep(500);
		responseFromPage = verifyAlignment(sitecoreAllignment,"alignment for text module",byVerifyAllignment);
		if (!responseFromPage.isTrue())return responseFromPage;
		if(!sitecoreTextModuleType.equals("type2")) {
			// Text color
			Thread.sleep(500);
			color = getNameOrColor(sitecoreTextColor, "color");
			responseFromPage = verifyTextColor(color, "text color", byVerifyTextColor);
			if (!responseFromPage.isTrue())return responseFromPage;
			// Primary CTA color
			if(sitecoreCtaCombo.contains("primary")) {
				Thread.sleep(500);
				color = getNameOrColor(sitecorePrimaryCtaColor, "color");
				responseFromPage = verifyBackgroundColor(color, "primary cta color", byVerifyPrimaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
			}

			// Secondary CTA color
			if(sitecoreCtaCombo.contains("secondary")) {
				Thread.sleep(500);
				color = getNameOrColor(sitecoreSecondaryCtaColor, "color");
				responseFromPage = verifyTextColor(color, "secondary cta color", byVerifySecondaryCTA);
				if (!responseFromPage.isTrue())return responseFromPage;
			}

		}
		// Primary CTA 
		if(sitecoreCtaCombo.contains("primary")) {
			Thread.sleep(500);
			responseFromPage = verifyCTA(verifyPrimaryCTATitle,"Split Module","Primary",byVerifyPrimaryCTA);
			if (!responseFromPage.isTrue())return responseFromPage;
			browseBack();
		}
		// SecondaryCTA	
		if(sitecoreCtaCombo.contains("secondary")) {
			Thread.sleep(500);	
			responseFromPage = verifyCTA(verifySecondaryCTATitle,"Split Module","Secondary",byVerifySecondaryCTA);
			if (!responseFromPage.isTrue())return responseFromPage;
			browseBack();	
		}

		return new ResponseFromPage(true,"details are verified successfully in frontend");
	}
	public ResponseFromPage verifyImage()throws Exception {
		ResponseFromPage responseFromPage = new ResponseFromPage(true,"image is verified successfully in frontend");
		WebElement imageFrontend = isPresent(By.xpath(damVerifyImagePrefix+image+damVerifyImageSuffix));
		if (imageFrontend == null) 
			return new ResponseFromPage(false,"image is not matching backend expected image: "+image);		
		return responseFromPage;		
	}


}
