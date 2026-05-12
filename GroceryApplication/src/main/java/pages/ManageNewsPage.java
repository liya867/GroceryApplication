package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
		public WebDriver driver;
		public ManageNewsPage(WebDriver driver) { // created a constructor
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//a[@onclick=\'click_button(1)\']") WebElement clicknewbutton;
		@FindBy(id = "news") WebElement Enternewscontent;
		@FindBy(name="create") WebElement clicksavebutton;
		@FindBy(xpath = "//a[@class='btn btn-rounded btn-primary' and @onclick='click_button(2)']") WebElement clicksearchbutton;
		@FindBy(name="un") WebElement searchalreadyaddednew;
		@FindBy(name="Search") WebElement clicksearchbuttonofsearchfeild;
		@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']") WebElement managealertmessage;
		@FindBy(className="close") WebElement searchednews;
		@FindBy(name="un") WebElement searchtablecontent;
		
		
		
		
		
		public ManageNewsPage clicknewbutton() {
			clicknewbutton.click();
			return this;
		}
		
		public ManageNewsPage Enternewscontent(String newscontent) {
			Enternewscontent.sendKeys(newscontent);
			return this;
		}
		
		public ManageNewsPage clicksavebutton() {
			clicksavebutton.click();
			return this;
		}
		
		public ManageNewsPage clicksearchbutton() {
			clicksearchbutton.click();
			return this;
		}
		
		public ManageNewsPage searchalreadyaddednew(String searchnewscontent) {
			searchalreadyaddednew.sendKeys(searchnewscontent);
			return this;
		}
		
		public ManageNewsPage clicksearchbuttonofsearchfeild() {
			clicksearchbuttonofsearchfeild.click();
			return this;
		}
		
		//assertion applying
		public String getmanagealertmessage() {
			return managealertmessage.getText();
		} 
		
		
		public boolean getsearchednews() {
			return searchednews.isDisplayed();
		}
		
		public boolean getsearchtablecontent() {
			return searchtablecontent.isDisplayed();
		}

}

