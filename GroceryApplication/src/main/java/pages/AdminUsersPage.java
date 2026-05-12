package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminUsersPage {
	public WebDriver driver;
	public AdminUsersPage(WebDriver driver) { // created a constructor
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	PageUtility page = new PageUtility();
	
	@FindBy(xpath = "//a[@onclick='click_button(1)']") WebElement clicknewbutton;
	@FindBy(id="username") WebElement username;
	@FindBy(id="password") WebElement password;
	@FindBy(id="user_type") WebElement usertypedropdown;
	@FindBy(name="Create") WebElement savebutton;
	@FindBy(className = "close") WebElement alerttext;
	
	
	@FindBy(xpath = "//a[@onclick='click_button(2)']") WebElement searchbuttonclick;
	@FindBy(id="un") WebElement searchusername;
	@FindBy(id="ut") WebElement searchuserdropdown;
	@FindBy(name="Search") WebElement Search;
	@FindBy(xpath = "//span[text()='Active']") WebElement statusisactive;
	
	@FindBy(xpath = "//td[text()='godislovw']") WebElement tablecontent;
	
	
	public AdminUsersPage clicknewbutton() {
		clicknewbutton.click();
		return this;
	}
	
	
	public AdminUsersPage username(String valueofusername) {
		username.sendKeys(valueofusername);
		return this;
		
	}
	
	public AdminUsersPage password(String valueofpassword) {
		password.sendKeys(valueofpassword);
		return this;
	}
	
	public AdminUsersPage usertypedropdown() {
		page.selectDragDropWithindex(usertypedropdown, 1);
		//Select obj = new Select(usertypedropdown);
		//obj.selectByIndex(1);
		return this;
	}
	
	public AdminUsersPage savebutton() {
		savebutton.click();
		return this;
	}
	
	
	
	//SEARCH PAGE
	public AdminUsersPage searchbuttonclick() {
		searchbuttonclick.click();
		return this;
	}
	
	public AdminUsersPage searchusername(String searchuser) {
		searchusername.sendKeys(searchuser);
		return this;
	}
	
	public AdminUsersPage searchuserdropdown() {
		page.selectDragDropWithindex(searchuserdropdown, 1); //page utility applying
		//Select obj = new Select(searchuserdropdown);
	//	obj.selectByIndex(1);
		return this;
	}
	
	
	public AdminUsersPage Search() {
	Search.click();
	return this;
	}
	
	//assertion applying
	public boolean getalerttext() {
		return alerttext.isDisplayed();
	}
	
	public String getstatusasactive() {
		return statusisactive.getText();
	}
	
	public boolean gettablecontent() {
		return tablecontent.isDisplayed();
		
	}
	
	
	
	
}
