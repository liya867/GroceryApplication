package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver) { // created a constructor
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	WaitUtility wait = new WaitUtility();
	
	
	@FindBy(name="username") WebElement username;
	@FindBy(name="password") WebElement password;
	@FindBy(xpath = "//button[text()='Sign In']") WebElement clicklogin;
	
	//assertion applying
	@FindBy(xpath="//p[text()='Dashboard']") WebElement dashboarddisplayed;
	@FindBy(xpath = "//b[text()='7rmart supermarket']") WebElement headingtext; 
	
	
	 
	
	
	public LoginPage enterusername(String usernamevalue) {
		username.sendKeys(usernamevalue);
		return this;
		
	}
	
	public LoginPage enterpassword(String passwordvalue) {
		password.sendKeys(passwordvalue);
		return this;
	}
	
	public HomePage clicklogin() {
		wait.waitUntilElementToBeClickable(driver, clicklogin); // wait applying
		clicklogin.click();
		return new HomePage(driver);
		
	}
	
	//assertion applying
	
	public boolean isdashboarddisplayed() {  // isdisplayed call cheyumbol return kittunnathu true or false aerikkum, its a boolean value so we had written boolean
		return dashboarddisplayed.isDisplayed();
		
	}
	
	
	public String getheadingtext() { // gettext method vach text get cheyanam. 
		return headingtext.getText();
	}
		
	}
	
	
	





