package testscripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import utilities.Excelutility;

public class LoginTest extends BaseClass {
	
	HomePage home;
	
	@Test(priority=1,description="user is trying to login with valid credentials", groups= {"smoke"})
	public void verifyuserloginwithvalidcredentials() throws IOException {
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		
		//assertion applying
		boolean dashboarddisplayed = login.isdashboarddisplayed();
		Assert.assertTrue(dashboarddisplayed, Constant.VALIDCREDENTIALERROR);

	}
	@Test(priority=2, description="user is trying to login with invalid credentials", retryAnalyzer=retry.Retry.class)
	public void verifyuserloginwithinvalidcredentials() throws IOException {
		String usernamevalue = Excelutility.readStringData(1, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(1, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).clicklogin();
		
		//assert equals applying
		String expected = "7rmart supermarket"; // directly nammal koduthu.
		String actual=login.getheadingtext();
		Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
		
	}
	
	@Test(priority=3, description="user is trying to login with valid user name and invalid password")
	public void verifyuserloginwithvalidusernameandinvalidpassword() throws IOException {
		String usernamevalue = Excelutility.readStringData(2, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(2, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).clicklogin();
		
		
		String expected = "7rmart supermarket";
		String actual=login.getheadingtext();
		Assert.assertEquals(actual, expected, Constant.INVALIDPASSWORDERROR);
		
		
	}
	
	@Test(priority=4, description="user is trying to login with invalid username and valid password", groups= {"smoke"}, dataProvider="loginProvider")
	public void verifyuserloginwithinvalidusernameandvalidpassword(String usernamevalue, String passwordvalue) throws IOException {
		//String usernamevalue = Excelutility.readStringData(3, 0, "LoginPage");
		//String passwordvalue = Excelutility.readStringData(3, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).clicklogin();
		String expected = "7rmart supermarket";
		String actual=login.getheadingtext();
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERNAMEERROR);
	}
	
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	}
	
	

}
