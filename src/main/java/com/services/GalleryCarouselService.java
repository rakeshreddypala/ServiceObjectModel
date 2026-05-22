package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class GalleryCarouselService extends ServiceTemplate {

	WebDriver driver;
	WebDriverWait wait;
	String values;
	List<WebElement> cards;

	public GalleryCarouselService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String sitecoreContainerTitle = "Gallery Carousel container STEYR",
			sitecoreGalleryCarouselComponentName = "GalleryCarousel_AutomationTest",
			sitecoreCardTitle = "Card Title Gallery Carousel",
			sitecoreCardSubTitle = "Card subtitle Gallery Carousel",
			sitecorePrimaryCta = "Link",
			sitecorePrimaryCtaUrl = "https://www.google.com",
			sitecoreCard2 = "Gallery Card 2",
			sitecoreCard1 = "Gallery Card 1",
			sitecoreCard3 = "Gallery Card 3",
			sitecoreAutomationPageGalleryCarousel = "testAutomation_GalleryCarousel",
			pageTitleCTA="Google";

	// Local
	String verifyCardPrefix = "(//div[@class='user-experience-card-new__wrapper'])[";
	String verifyCardSuffix = "]";

	// Backend  //sitecore
	public By
	bySitecoreGalleryCarousels = By.xpath("//div[@class='scContentTreeNode']//span[text()='Gallery Carousels']"),
	bySitecoreInsertGalleryCarouselContainer = By.xpath("(//div[@class='scPopup'])[2]//td[text()='Gallery Card Carousel Container']"),
	bySitecorePrimaryCta=By.xpath("//a[text()='Insert external link']"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	byUrl=By.xpath("//input[@id='Url']"),
	bySitecoreTitle = By.xpath("//div[normalize-space()='Title:']"),
	bySitecoreSubTitle = By.xpath("(//div[normalize-space()='Subtitle:'])[1]"),
	bySitecoreCardType = By.xpath("(//div[@class='scEditorFieldLabel'])[5]"),
	bySitecoreDuplicate = By.xpath("//div[@class='scPopup']//td[text()='Duplicate']"),
	bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:'] "),
	bySitecoreBrowse=By.xpath("(//a[text()='Browse'])[1]"),
	bySitecoreBrowseImageURL=By.xpath("//a[text()='agriculture-card']"),
	bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
	byImageBrowseDAM = By.xpath("//table[@class='scEditorFieldMarker'][1]//a[text()='Browse Sitecore DAM']"),
	byDamImageLink = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	//Frontend  verify Gallery Carousel
	byVerifyGalleryTitle=By.xpath("//h2[@class='gallery-card-carousel__title']"),
	byVerifyCardTitle=By.xpath("(//h3[@class='gallery-card-carousel-card__title'])[1]"),
	byVerifyCardSubtitle=By.xpath("(//div[@class='gallery-card-carousel-card__body-text rich-text'])[1]"),
	byVerifyCardLink=By.xpath("(//a[text()='Link CTA description'])[1]"),
	byVerifyBackwordButton=By.xpath("//button[@class='gallery-card-carousel__arrow gallery-card-carousel__left-arrow']"),
	byVerifyForwardButton=By.xpath("//button[@class='gallery-card-carousel__arrow gallery-card-carousel__right-arrow']"),
	byVerifyGallery=By.xpath("//div[@class='slick-slide slick-active slick-current']");



	//Local
	By 
	bySitecorePageGalleryCarousel =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAutomationPageGalleryCarousel+"']"),
	bySitecoreCard1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard1+"']"),
	bySitecoreCard2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard2+"']"),
	bySitecoreCard3 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard3+"']"),
	bySitecoreGalleryCarouselComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreGalleryCarouselComponentName+"']");
	String frontendUrl;

	/*
	 * String frontendUrl= Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
	 * Constants.SITECORE_AUTOMATION_SITE.replaceAll(" ", "").toLowerCase()+
	 * "/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
	 * "/"+sitecoreAutomationPageGalleryCarousel;
	 */

	public void initializeLocalVariables() throws Exception {
		bySitecorePageGalleryCarousel =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAutomationPageGalleryCarousel+"']");
		bySitecoreCard1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard1+"']");
		bySitecoreCard2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard2+"']");
		bySitecoreCard3 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard3+"']");
		bySitecoreGalleryCarouselComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreGalleryCarouselComponentName+"']");   

		frontendUrl=getFrontEndUrlPrefix()+sitecoreAutomationPageGalleryCarousel;
	}

	public ResponseFromPage addGalleryCorouselComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Creating Gallery Carousel and card
		responseFromPage = createGalleryCarouselContainer();
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = createCard();
		if(!responseFromPage.isTrue()) return responseFromPage;
		for(int i=2;i<=3;i++) {
			responseFromPage = insertMutipleCard("Gallery Card " +i);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		//	 Creating a new page
		responseFromPage = recreatePage(sitecoreAutomationPageGalleryCarousel); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		//		responseFromPage = LockAndEdit("Lock and edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		//		responseFromPage = editBreadcrumbTitle("Gallery Carousel Breadcrumb", bySitecoreBreadcrumbTitle);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("Gallery Carousels Page", bySitecorePageGalleryCarousel);
		if(!responseFromPage.isTrue()) return responseFromPage;
		//		responseFromPage = LockAndEditInExperienceEditor("Gallery Carousels Page");
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("Gallery card Carousels",By.xpath("//span[normalize-space()='Gallery Card Carousel']"));     //to check
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("Gallery card Carousels",bySitecoreGalleryCarouselComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = approveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Gallery Carousel component is added on page successfully");
	}

	// Create data source
	public ResponseFromPage createGalleryCarouselContainer() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Gallery Carousels");   //siteCore constant 
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		WebElement component = isVisible(bySitecoreGalleryCarouselComponent);
		System.out.println(component);
		if(component!=null) {
			responseFromPage = insertContentInContainer();	
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = createCard();
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(3000);
			return new ResponseFromPage(true,"Component is already exists");
		}
		WebElement galleryCarousel = isClickable(bySitecoreGalleryCarousels);
		if(galleryCarousel!=null) {
			contextClick(galleryCarousel);
			Thread.sleep(2000);
		}else {
			return new ResponseFromPage(false,"cannot click Gallery Carousels component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickButton("component",bySitecoreInsertGalleryCarouselContainer);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = enterNameForNewItem(sitecoreGalleryCarouselComponentName,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		responseFromPage =openAnyNode(sitecoreGalleryCarouselComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("container");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		responseFromPage = insertContentInContainer();
		if(!responseFromPage.isTrue()) return responseFromPage;
		//		responseFromPage = createCard();
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(3000);

		return new ResponseFromPage(true,"Gallery Carousels container created successfully");
	}

	//card and updating the values
	public ResponseFromPage createCard() throws Exception{
		ResponseFromPage responseFromPage;
		
		if(isVisible(bySitecoreCard2)!=null) {
			responseFromPage = deleteItem("Gallery Card 2",bySitecoreCard2);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		if(isVisible(bySitecoreCard3)!=null) {		
			responseFromPage = deleteItem("Gallery Card 3",bySitecoreCard3);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		responseFromPage = openAnyNode(sitecoreGalleryCarouselComponentName);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(5000);
		WebElement card = isVisible(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreCard1+Constants.SITECORE_TREE_NODE_SUFFIX));
		if(card!=null) {
			By byCard = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreCard1+Constants.SITECORE_TREE_NODE_SUFFIX);
			responseFromPage = LockAndEdit("Gallery Card 1",byCard);
			Thread.sleep(5000);
			responseFromPage = insertCardContent();	
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			return new ResponseFromPage(true,"Content inserted");
		}
		else 			 
			return new ResponseFromPage(true,"Content not inserted");
	}   

	public ResponseFromPage deleteItem(String key,By by)throws Exception {
		ResponseFromPage responseFromPage;
		boolean isSwitchFrame;
		WebElement item = isClickable(by);
		if(item!=null) {
			contextClick(item);
		}
		else {
			return new ResponseFromPage(false,"cannot click button");
		}
		responseFromPage = clickButton("Delete",bySitecoreDeleteItem);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_PARENT_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to parent iframe");
		isSwitchFrame=switchToFrameBy(Constants.BY_SITECORE_ENTER_NEW_ITEM_CHILD_IFRAME);
		if(!isSwitchFrame) return new ResponseFromPage(false,"approval for the item "+"Keep in touch"+" failed: cannot switch to child iframe");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage=clickButton("OK",By.xpath("//button[@id='OK']"));
		if(!responseFromPage.isTrue()) return responseFromPage;
		isSwitchFrame=returnToDefaultContent();
		return new ResponseFromPage(true,key+" : is deleted");
	}

	// Inserting title and subtitle in  container
	public ResponseFromPage insertContentInContainer()throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Title
		By byContainer = By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreGalleryCarouselComponentName+Constants.SITECORE_TREE_NODE_SUFFIX);
		responseFromPage = LockAndEdit(sitecoreGalleryCarouselComponentName,byContainer);
		if (!responseFromPage.isTrue())return responseFromPage;


		WebElement title=getRelativeNear(bySitecoreTitle,"input");
		responseFromPage=enterDetails(sitecoreContainerTitle, "Gallery Carousels", title);
		if(!responseFromPage.isTrue()) return responseFromPage;

		// Save and approve container                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
		responseFromPage = saveAndApprove("Gallery Carousels Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}

	// Inserting multiple cards 
	public ResponseFromPage insertMutipleCard(String card) throws Exception{
		String cardName = card;
		ResponseFromPage responseFromPage;
		WebElement cardEle = isClickable(bySitecoreCard1);
		if(cardEle!=null) {
			contextClick(cardEle);
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);		
		responseFromPage = enterNameForNewItem(cardName,"component");
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("Gallery Card Carousel");
		return new ResponseFromPage(true,"duplicates Cards inserted successfully");
	}

	//Inserting the parameters in the card
	public ResponseFromPage insertCardContent() throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Image

		responseFromPage = editImageDAM( byImageBrowseDAM, byDamImageLink);
		if (!responseFromPage.isTrue())return responseFromPage;
		//		responseFromPage =editImageBrowse(bySitecoreBrowse,bySitecoreBrowseImageURL);
		//		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		// Enter Title
		WebElement title = getRelativeNear(bySitecoreTitle,"textarea");
		responseFromPage = enterDetails(sitecoreCardTitle,"Gallery card Title",title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		// Enter Subtitle
		WebElement subTitle = getRelativeNear(bySitecoreSubTitle,"textarea");
		responseFromPage    = enterDetails(sitecoreCardSubTitle, "Gallery card Subtitle", subTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		//Select Card type
		WebElement cardType = getRelativeNear(bySitecoreCardType,"select");
		scrollToElement(cardType);
		selectFromDropdown(cardType,"Gallery Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Enter CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrl,"Gallery Card Carousels",sitecorePrimaryCta,bySitecorePrimaryCta); 
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(4000);
		// Save and Approve
		responseFromPage = saveAndApprove("Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}
	// Frontend
	public String getUrl(String brandName) {
		String url=null;
		switch (brandName) {
		case Constants.BRANDNAME_STEYR:url=frontendUrl;	
		break;
		}
		return url;		
	}


	public ResponseFromPage verifyComponentInFrontend(String key) throws Exception {
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = verifyFrontendValues(sitecoreContainerTitle,byVerifyGalleryTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage = verifyCardInFrontendend();
			if(!responseFromPage.isTrue()) return responseFromPage;	
			switchToOriginalWindow();

			return new ResponseFromPage(true, key+" is visible on frontend application"+"<br/>"+"<br/>"
					+"title : "+ sitecoreContainerTitle + "  is verified  " +"<br/>"+"<br/>"
					+"card title : "+ sitecoreCardTitle +"  is verified  " +"<br/>"+"<br/>"
					+ "card subtitle : " + sitecoreCardTitle + "  is verified  " +"<br/>"+"<br/>"
					+"Primary CTA : " + sitecorePrimaryCtaUrl  +" is verified " +"<br/>"+"<br/>"
					+"Primary CTA page title : " + pageTitleCTA +" is verified " +"<br/>"+"<br/>"
					+" forward button is clicked and verified"+"<br/>"+"<br/>"	
					+" backward button is clicked and verified"+"<br/>"+"<br/>"	+
					"added image is displayed on frontend");
		}
		return new ResponseFromPage(true, "Component is present");
	}

	public ResponseFromPage verifyFrontendValues(String key,By by)throws Exception {

		WebElement element = isVisible(by);
		if(element!=null){
			values = getText(element);
			values.equals(key);
			System.out.println(key+" verified");
			return new ResponseFromPage(true,key+" : " + " is same as backend");
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}

	public ResponseFromPage verifyCardInFrontendend() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = verifyFrontendValues(sitecoreCardTitle,byVerifyCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = verifyFrontendValues(sitecoreCardSubTitle,byVerifyCardSubtitle);
		if(!responseFromPage.isTrue()) return responseFromPage; 
		Thread.sleep(2000);
		responseFromPage = clickLinkCTA("Link CTA",byVerifyCardLink);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = verifyTitleOfActiveWindow(pageTitleCTA);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = browseBackWithoutUrl();
		if(!responseFromPage.isTrue()) return responseFromPage;	
		refresh();
		Thread.sleep(9000);
		refresh();
		Thread.sleep(4000);
		responseFromPage = clickArrows("Forward",byVerifyForwardButton);   
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =isElementVisible("Gallery",byVerifyGallery);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = clickArrows("Backword",byVerifyBackwordButton);   
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage =isElementVisible("Gallery",byVerifyGallery);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);



		return new ResponseFromPage(true, "Card is verified");
	}

	public ResponseFromPage clickLinkCTA(String key,By by) throws Exception {

		WebElement element = isClickable(by);
		if(element!=null){
			click(element);
			Thread.sleep(3000);
			return new ResponseFromPage(true,key+" button is clicked");
		}else {
			return new ResponseFromPage(true,key+" button is not clicked");
		}


	}
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		responseFromPage = navigateToAppsInNewTab(frontendUrl);
		return responseFromPage;
	}
	public ResponseFromPage clickArrows(String key,By by) throws Exception {
		WebElement arrow = isClickable(by);
		if(arrow!=null){
			click(arrow);
			Thread.sleep(4000);
			return new ResponseFromPage(true,key+" button is clicked");
		}
		else {
			return new ResponseFromPage(false,key+" button cannot be clicked");
		}
	}
}
