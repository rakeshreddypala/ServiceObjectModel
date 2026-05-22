package com.services;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.Constants;
import com.utils.ResponseFromPage;

public class UserExperienceService extends ServiceTemplate {
	
	WebDriver driver;
	WebDriverWait wait;
	String values,frontEndUrl;
	List<WebElement> cards;
	int randomCard;

	public UserExperienceService(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Configuration
	public String sitecoreContainerTitle = "Experiencing STEYR";
	public String sitecoreContainerSubTitle = "Learn more from real customers that depend on us";
	public String sitecoreUserExperienceComponentName = "User_Experience_AutomationTest";
	public String sitecoreCardTitle = "Card Title User Experience";
	public String sitecoreCardSubTitle = "Card subtitle User Experience";
	public String sitecorePrimaryCta = "Link";
	public String sitecorePrimaryCtaUrl = "https://www.google.com";
	public String sitecoreCard = "Cards";
	public String sitecoreCard1 = "Card 1";
	public String sitecoreCard2 = "Card 2";
	public String sitecoreCard3 = "Card 3";
	public String sitecoreAutomationPageUserExperience = "testAutomation_userExperience";
	public String sitecoreBreadcrumbTitle = "User Experience Breadcrumb Title";
	public String verifyCTATitle = "Google"; 
	
	// Local
	String verifyCardPrefix = "(//div[@class='user-experience-card-new__wrapper'])[";
	String verifyCardSuffix = "]";
    
	// Backend 
	public By
	
    bySitecoreTestimonial = By.xpath("//div[@class='scContentTreeNode']//span[text()='Testimonials']"),
    bySitecoreInsertUserExperience = By.xpath("(//div[@class='scPopup'])[2]//td[text()='User Experience Container']"),
    bySitecoreInsertCard = By.xpath("(//div[@class='scPopup'])[2]//td[text()='User Experience Card']"),
    bySitecorePrimaryCta=By.xpath("//div[text()='Read More Link:']/..//a[@href='#'][text()='Insert external link']"),
	bySitecoreLinkDescription=By.xpath("//input[@id='Text']"),
	byUrl=By.xpath("//input[@id='Url']"),
	bySitecoreOkButton=By.xpath("//button[@id='OK']"),
	bySitecoreTitle = By.xpath("(//div[normalize-space()='Title:'])[1]"),
    bySitecoreSubTitle = By.xpath("(//div[normalize-space()='Subtitle:'])[1]"),
	bySitecoreCardType = By.xpath("//div[normalize-space()='Card Type:']"),
	bySitecoreBrowseDAM = By.xpath("(//div[normalize-space()='Image:']/..//a[@href='#'][normalize-space()='Browse Sitecore DAM'])[1]"),
	bySitecoreImageURL = By.xpath("(//input[@class='scContentControlImage'])[1]"),
	bySitecoreDeleteItem=By.xpath("//td[normalize-space()='Delete']"),
	bySitecoreDuplicate = By.xpath("//div[@class='scPopup']//td[text()='Duplicate']"),
	bySitecoreBreadcrumbTitle = By.xpath("//div[text()='Breadcrumb Title:'] "),
	
	//Frontend  verify
	byVerifyCards = By.xpath("//img[@class='user-experience-card-new__image false']"),
	byVerifyFrontendTitle = By.xpath("//h2[@class ='user-experience-new__title']"),
	byVerifyFrontendSubTitle = By.xpath("//p[@class='user-experience-new__subtitle']"),
	byVerifyFrontendCardTitle = By.xpath("//div[@class='user-experience-card-new__title']"),
	byVerifyFrontendCardSubtitle = By.xpath("//div[@class='user-experience-card-new__subtitle']");
	
	//Local
	By 
	bySitecorePageUserExperience =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAutomationPageUserExperience+"']"),
	bySitecoreCard1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard1+"']"),
    bySitecoreCard2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard2+"']"),
    bySitecoreCard3 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard3+"']"),
    bySitecoreUserExperienceComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreUserExperienceComponentName+"']");
	
	/*
	 * //String frontendUrl= Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
	 * getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
	 * "/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
	 * "/"+sitecoreAutomationPageUserExperience;
	 */
	
	public void initializeLocalVariables() {
		bySitecorePageUserExperience =By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreAutomationPageUserExperience+"']");
		bySitecoreCard1 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard1+"']");
	    bySitecoreCard2 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard2+"']");
		bySitecoreCard3 = By.xpath("//a[@class='scContentTreeNodeNormal']//following::span[text()='"+sitecoreCard3+"']");
	    bySitecoreUserExperienceComponent = By.xpath("//div[@class='scContentTreeNode']//span[text()='"+sitecoreUserExperienceComponentName+"']");   
		/*
		 * frontendUrl = Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR+
		 * getSiteCoreAutomationSite().replaceAll(" ", "").toLowerCase()+
		 * "/"+Constants.SITECORE_FRONTEND_URL_PREFIX_STEYR_AGRICULTURE+
		 * sitecoreAutomationPageUserExperience;
		 */ 
	}
	
	public ResponseFromPage addUserExperienceComponent() throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = reachAutomationSite();
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Creating user experience 
		responseFromPage = createUserExperience();
		if(!responseFromPage.isTrue()) return responseFromPage;
		// creating card
		responseFromPage = createCard();
		if(!responseFromPage.isTrue()) return responseFromPage;
		for(int i=2;i<=3;i++) {
			responseFromPage = insertMutipleCard("Card "+i);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		// Creating a new page
		responseFromPage = recreatePage(sitecoreAutomationPageUserExperience); //to do site core
		if(!responseFromPage.isTrue()) return responseFromPage;
		WebElement breadcrumTitle = getRelativeNear(bySitecoreBreadcrumbTitle,"input");
		responseFromPage = enterDetails(sitecoreBreadcrumbTitle,"Breadcrumb Title", breadcrumTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage =  clickButton("Save",Constants.BY_SITECORE_ENTER_NEW_ITEM_SAVE);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
//		responseFromPage = LockAndEdit("Lock and edit", Constants.BY_SITECORE_LOCK_AND_EDIT);
//		if(!responseFromPage.isTrue()) return responseFromPage;
//		responseFromPage = editBreadcrumbTitle("User Experience Breadcrumb", bySitecoreBreadcrumbTitle);
//		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = openInExperienceEditor("User Experience Page", bySitecorePageUserExperience);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = LockAndEditInExperienceEditor("User Experience Page");
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = quickInsertBelowInExperienceEditor();  
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = selectEditorialRendering("User Experience",By.xpath("//span[normalize-space()='User Experience']"));     //to check
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = selectAssociatedComponent("User Experience",bySitecoreUserExperienceComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;	
		Thread.sleep(1000);
		responseFromPage = saveInExperienceEditor();
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		return new ResponseFromPage(true,"<b>"+"User experience " +"</b>"+" component is added successfully"+"</br>"
		             +"Content entered : "+"</br>" +
				      "Card Title : "+"<b>"+sitecoreCardTitle+"</b>"+"</br>" +
		              "Card Subtitle : "+"<b>"+sitecoreCardSubTitle+"</b>"+"</br>"+
				      "Primary CTA : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>");
	}

	// Create user experience in data source
	public ResponseFromPage createUserExperience() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Data");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		responseFromPage = openAnyNode("Testimonials");   
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		
		WebElement component = isVisible(bySitecoreUserExperienceComponent);
		  System.out.println(component);
		  if(component!=null) {
			  System.out.println("----");
			  responseFromPage = clickButton("Component",component); 
			  if(!responseFromPage.isTrue()) return responseFromPage; 
			  responseFromPage = LockAndEdit("User Experience",bySitecoreUserExperienceComponent); 
			  if(!responseFromPage.isTrue()) return responseFromPage; 
			  Thread.sleep(1000);
			  responseFromPage = insertContentInContainer();
			  if(!responseFromPage.isTrue())return responseFromPage; 
			  return new ResponseFromPage(true,"Component is already exists"); 
		 }
		WebElement testiomnial = isClickable(bySitecoreTestimonial);
		if(testiomnial!=null) {
			contextClick(testiomnial);
		}
		else {
			return new ResponseFromPage(false,"cannot click testimonial component button");
		}
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component",bySitecoreInsertUserExperience);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreUserExperienceComponentName,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = insertContentInContainer();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"User Experience container created successfully");
	}
	
	//Checking existing card and updating the values
	public ResponseFromPage createCard() throws Exception{
		ResponseFromPage responseFromPage;
		Thread.sleep(1000);
		System.out.println("Cards ----");
		WebElement open = getRelativeLeft(By.xpath(Constants.SITECORE_TREE_NODE_PREFIX+sitecoreUserExperienceComponentName+
																			Constants.SITECORE_TREE_NODE_SUFFIX),"img");
		WebElement element = isElementClickable(open);
		if(element!=null){
			System.out.println("Node is opened  ++++++");
			if(getAttribute(element,"src").contains("collapsed")) {
				clickByJs("Clicked", element);
				Thread.sleep(1000);
				System.out.println("Opened node");
			}
		}
	    Thread.sleep(1000);
		if(isVisible(bySitecoreCard2)!=null) {
			responseFromPage = deleteItem("Card 2",bySitecoreCard2);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
		}
		if(isVisible(bySitecoreCard3)!=null) {		
			responseFromPage = deleteItem("Card 3",bySitecoreCard3);
			if(!responseFromPage.isTrue()) return responseFromPage;
		}
		WebElement card = isVisible(bySitecoreCard1);
		if(card!=null) {
			System.out.println("in Cards");
			responseFromPage = clickButton("Component",card);
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = LockAndEdit("Card 1",bySitecoreCard1);
			if(!responseFromPage.isTrue()) return responseFromPage;
			Thread.sleep(1000);
			responseFromPage = insertCardContent();	
			if(!responseFromPage.isTrue()) return responseFromPage;
			return new ResponseFromPage(true,"Content inserted");
		}
		else {
			return new ResponseFromPage(false,"Content not inserted");
		}
	}
          
	  public ResponseFromPage insertCard() throws Exception{
		  ResponseFromPage responseFromPage ;
          WebElement userExp = isClickable(bySitecoreUserExperienceComponent);
		  if(userExp!=null) {
			contextClick(userExp);
		   }
		   else {
			return new ResponseFromPage(false,"cannot click User Experience component button");
		    }
		responseFromPage = clickButton("insert",Constants.BY_SITECORE_INSERT);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = clickButton("component",bySitecoreInsertCard);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = enterNameForNewItem(sitecoreCard,"component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage=insertCardContent();
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Card is created successfully");
	}
	
	// Inserting title and subtitle in user experience container
	public ResponseFromPage insertContentInContainer()throws Exception {
		ResponseFromPage responseFromPage;
		responseFromPage = LockAndEdit("User Experience",bySitecoreUserExperienceComponent);
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Enter Title
		WebElement title=getRelativeNear(bySitecoreTitle,"input");
		responseFromPage=enterDetails(sitecoreContainerTitle, "User Experience", title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		System.out.println("Entered title");
		// Enter Subtitle
		WebElement subTitle = getRelativeNear(bySitecoreSubTitle, "input");
		responseFromPage = enterDetails(sitecoreContainerSubTitle, "User Experience", subTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		System.out.println("entered subtile");
		// Save and approve container                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
		responseFromPage = saveAndApprove("User Experience Component");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	 }
	
	// Inserting multiple cards 
     public ResponseFromPage insertMutipleCard(String card) throws Exception{
		String cardName = card;
		ResponseFromPage responseFromPage;
		WebElement cardEle = isClickable(bySitecoreCard1);
		if(card!=null) {
			contextClick(cardEle);
		}
		else {
			return new ResponseFromPage(false,"cannot click card");
		}
		responseFromPage = clickButton("Duplicate",bySitecoreDuplicate);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = enterNameForNewItem(cardName,"component");
		Thread.sleep(1000);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = saveAndApprove("User Experience Card");
		return new ResponseFromPage(true,"Card inserted component successfully");
		}
	
	//Inserting the parameters in the card
	public ResponseFromPage insertCardContent() throws Exception {
		ResponseFromPage responseFromPage;
		// Enter Image
		responseFromPage = editImageDAM(bySitecoreBrowseDAM,bySitecoreImageURL);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(2000);
		// Enter CTA
		responseFromPage = editCTA(sitecorePrimaryCtaUrl,"User Experience",sitecorePrimaryCta,bySitecorePrimaryCta); //
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		// Enter Title
		WebElement title = getRelativeNear(bySitecoreTitle,"textarea");
		responseFromPage=enterDetails(sitecoreCardTitle,"User Experience Title",title);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		// Enter Subtitle
		WebElement subTitle = getRelativeNear(bySitecoreSubTitle,"textarea");
		responseFromPage = enterDetails(sitecoreCardSubTitle, "User Experience Subtitle", subTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		//Select Card type
		WebElement cardType = getRelativeNear(bySitecoreCardType,"Select");
		scrollToElement(cardType);
		selectFromDropdown(cardType,"Testimonial Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		// Save and Approve
		responseFromPage = saveAndApprove("Card");
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Content added to item successfully");
	}
	
	public ResponseFromPage navigateToFrontEnd() throws Exception{
		ResponseFromPage responseFromPage;
		frontEndUrl = getFrontEndUrlPrefix()+ sitecoreAutomationPageUserExperience;
		responseFromPage = navigateToAppsInNewTab(frontEndUrl);
		if (!responseFromPage.isTrue())return responseFromPage;
		return responseFromPage;
	}
	
	public ResponseFromPage verifyComponentInFrontend(String key) throws Exception {
		ResponseFromPage responseFromPage;
		if(getBrandName().equals(Constants.BRANDNAME_STEYR)) {
			responseFromPage = verifyFrontendValues(sitecoreContainerTitle,byVerifyFrontendTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage = verifyFrontendValues(sitecoreContainerSubTitle,byVerifyFrontendSubTitle);
			if(!responseFromPage.isTrue()) return responseFromPage;	
			responseFromPage = verifyCardInFrontendend();
			if(!responseFromPage.isTrue()) return responseFromPage;
			responseFromPage = browseBackWithoutUrl();
			if(!responseFromPage.isTrue()) return responseFromPage;		
			switchToOriginalWindow();
			//log out
			//responseFromPage=logOutSitecoreBackend();
			if(!responseFromPage.isTrue()) return responseFromPage;	
			return new ResponseFromPage(true,"Component name : "+"<b>"+key+"</b>"+" is visible on frontend application"+
					"<br/>"+"Frontend values : "+"</br>" 
					       +"Card Title : "+"<b>"+sitecoreCardTitle+"</b>"+"</br>" +
		                   "Card Subtitle : "+"<b>"+sitecoreCardSubTitle+"</b>"+"</br>"+
				           "Primary CTA : "+"<a href=\""+sitecorePrimaryCtaUrl+"\">"+sitecorePrimaryCtaUrl+"</a>"+"</br>"+
				           "Clicked : "+"<b>"+"Card "+randomCard+"</b>"+" Navigate to : " +"<b>"+verifyCTATitle+"</b>"+"</br>"
					);
		   }
		return new ResponseFromPage(true, "Component is present");
	 }
	
	public ResponseFromPage verifyFrontendValues(String key,By by)throws Exception {
		WebElement element = isVisible(by);
		if(element!=null){
			values = getText(element);
			if(values.equals(key)) {
				System.out.println(key+" verified");
				return new ResponseFromPage(true,key+" : " + " is same as backend");
			}
			else {
				return new ResponseFromPage(false,"cannot find the element ");
		     }
		}
		else {
			return new ResponseFromPage(false,key+" cannot be validated");
		}
	}
	
	public ResponseFromPage verifyCardInFrontendend() throws Exception{
		ResponseFromPage responseFromPage;
		cards = areVisible(byVerifyCards);
		int noOfCards = cards.size();
		System.out.println("no of cards available" +noOfCards);
		//int randomCard = (new Random().nextInt(noOfCards))+1;
		randomCard = getRandomNo(noOfCards);
		System.out.println(randomCard);
		//WebElement card = isVisible(By.xpath("(//img[@class='user-experience-card-new__image false'])[1]"));
		WebElement element = cards.get(randomCard-1);
		moveToElement(element);
		System.out.println("Hower the card");
		responseFromPage = verifyFrontendValues(sitecoreCardTitle,byVerifyFrontendCardTitle);
		if(!responseFromPage.isTrue()) return responseFromPage;
		responseFromPage = verifyFrontendValues(sitecoreCardSubTitle,byVerifyFrontendCardSubtitle);
		if(!responseFromPage.isTrue()) return responseFromPage; 
		Thread.sleep(1000);
		responseFromPage = clickButton("Card",By.xpath(verifyCardPrefix+randomCard+verifyCardSuffix));
		if(!responseFromPage.isTrue()) return responseFromPage;
		Thread.sleep(1000);
		responseFromPage = verifyTitleOfActiveWindow(verifyCTATitle);    
		if(!responseFromPage.isTrue()) return responseFromPage;
		return new ResponseFromPage(true,"Card is verified");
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
}