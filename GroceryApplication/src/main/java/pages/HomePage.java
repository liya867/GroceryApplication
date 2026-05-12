package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;
	public HomePage(WebDriver driver) { // created a constructor
		this.driver=driver;
		PageFactory.initElements(driver, this);

}
	

	@FindBy(xpath = "//a[@data-toggle='dropdown']") WebElement adminclick;
	@FindBy(xpath = "//a[contains(@class,'dropdown-item') and contains(@href,'logout')]") WebElement logoutclick;
	
	@FindBy(xpath = "//p[text()='Admin Users']") WebElement adminusers;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and contains(@class,'small-box-footer')]") WebElement adminmoreinfo;
	@FindBy(xpath = "//a[@onclick='click_button(1)']") WebElement newicon;
	@FindBy(xpath = "//a[@class='small-box-footer' and @href='https://groceryapp.uniqassosiates.com/admin/list-contact']") WebElement managemoreinfo;
	@FindBy(xpath = "//a[@class='small-box-footer' and contains(@href,'list-news')]") WebElement managenewsmoreinfo;
	
	//assertion for homepage
	@FindBy(xpath = "//b[text()='7rmart supermarket']") WebElement headingtext;
	
	
	
	
	
	
	
	
	
	
public HomePage adminclick() {
		adminclick.click();
		return this;
	}
	
	
public LoginPage logoutclick() {
		logoutclick.click();
		return new LoginPage(driver);
	}
	
	

	
	public AdminUsersPage adminmoreinfo() {
		adminmoreinfo.click();
		return new AdminUsersPage(driver);
	}
	
	
	
	
	public ManageContactPage managemoreinfo() {
		managemoreinfo.click();
		return new ManageContactPage(driver);
	}
	
	public ManageNewsPage managenewsmoreinfo() {
		managenewsmoreinfo.click();
		return new ManageNewsPage(driver);
	}
	
	
	//assertion for homepage
	
	public String getheadingtext() { // gettext method vach text get cheyanam. 
		return headingtext.getText();
	}

}
