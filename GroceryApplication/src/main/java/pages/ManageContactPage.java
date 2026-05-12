package pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageContactPage {
	
	public WebDriver driver;
	public  ManageContactPage(WebDriver driver) { // created a constructor
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	PageUtility manage = new PageUtility();
	
	@FindBy(xpath="//i[@class='fas fa-edit']") WebElement actionbutton;
	@FindBy(id="phone") WebElement phonenumber;
	@FindBy(id="content") WebElement address;
	@FindBy(name="Update") WebElement update;
	@FindBy(className="close") WebElement crossbutton;
	
	
	
	
	public ManageContactPage actionbutton() {
		actionbutton.click();
		return this;
	}
	
	public ManageContactPage phonenumber(String valueofphonenumber) {
		phonenumber.clear();
		phonenumber.sendKeys(valueofphonenumber);
		return this;
	}
	
	public ManageContactPage address(String valueofaddress) {
		address.clear();
		address.sendKeys(valueofaddress);
		return this;
	}
	
	
public ManageContactPage updatebutton() {
	manage.clickWithJSexecutor(driver, update); // page utility
	//JavascriptExecutor js = (JavascriptExecutor)driver; 
	//js.executeScript("arguments[0].click();",update);
	return this;
}

public boolean getcrossbutton() {
	return crossbutton.isDisplayed();
}



	
	

}
