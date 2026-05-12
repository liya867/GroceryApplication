package testscripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import utilities.Excelutility;

public class HomeTest extends BaseClass {
	HomePage home;
	
	@Test(description="user is able to logout")
	public void verifyuserisabletologout() throws IOException {
		
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		home.adminclick();
		login = home.logoutclick();
	
		//assertion applying
		String expected = "7rmart supermarket";
		String actual=login.getheadingtext();
		Assert.assertEquals(actual, expected, Constant.UNABLETOLOGOUTERROR);
	
				
		
	}
}

