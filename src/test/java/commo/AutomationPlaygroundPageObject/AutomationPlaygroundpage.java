package commo.AutomationPlaygroundPageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class AutomationPlaygroundpage {
	
	
	@FindBy(xpath = "//label[text()='Am i Selenium Expecrt:']/parent::div//select[@id='city']")
	private WebElement seleniumExpertDropDown;
		
			
		 @FindBy(id=("username"))
		  private WebElement EnterusernameTextField;
			  
		 @FindBy(id="email")
		  private WebElement EnteremailTextField;
		 
		 @FindBy(id="pwd")
		  private WebElement EnterpasswordusernameTextField;
		 
		 @FindBy(id="comments")
		 private WebElement TypeyourcommentsTextField;
		 
		 @FindBy(xpath="//input[@id='male']")
			private WebElement MaleRadioButton;
		 
		 @FindBy(xpath="//input[@value='Reading']")
			private WebElement ReadingCheckbox;
		 
		 @FindBy(xpath="//input[@value='Sports']")
		    private WebElement SportsCheckbox;
		 
		 public AutomationPlaygroundpage(WebDriver driver) {
				
				PageFactory.initElements(driver,this);
		 }

		 public WebElement getEnterusernameTextField() {
			 return EnterusernameTextField;
		 }

		 public void setEnterusernameTextField(WebElement enterusernameTextField) {
			 EnterusernameTextField = enterusernameTextField;
		 }

		 public WebElement getEnteremailTextField() {
			 return EnteremailTextField;
		 }

		 public void setEnteremailTextField(WebElement enteremailTextField) {
			 EnteremailTextField = enteremailTextField;
		 }

		 public WebElement getEnterpasswordusernameTextField() {
			 return EnterpasswordusernameTextField;
		 }

		 public void setEnterpasswordusernameTextField(WebElement enterpasswordusernameTextField) {
			 EnterpasswordusernameTextField = enterpasswordusernameTextField;
		 }

		 public WebElement getTypeyourcommentsTextField() {
			 return TypeyourcommentsTextField;
		 }

		 public void setTypeyourcommentsTextField(WebElement typeyourcommentsTextField) {
			 TypeyourcommentsTextField = typeyourcommentsTextField;
		 }

		 public WebElement getMaleRadioButton() {
			 return MaleRadioButton;
		 }

		 public void setMaleRadioButton(WebElement maleRadioButton) {
			 MaleRadioButton = maleRadioButton;
		 }

		 public WebElement getReadingCheckbox() {
			 return ReadingCheckbox;
		 }

		 public void setReadingCheckbox(WebElement readingCheckbox) {
			 ReadingCheckbox = readingCheckbox;
		 }

		 public WebElement getSportsCheckbox() {
			 return SportsCheckbox;
		 }

		 public void setSportsCheckbox(WebElement sportsCheckbox) {
			 SportsCheckbox = sportsCheckbox;
		 }
		 
		 
		 
		 
		  
	}




	
	
	
