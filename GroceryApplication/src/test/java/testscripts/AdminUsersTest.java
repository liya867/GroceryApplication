package testscripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.Excelutility;
import utilities.RandomDataUtility;

public class AdminUsersTest extends BaseClass {
	HomePage home;
	AdminUsersPage admin;
	
	@Test(description="user is able to enter username value")
	public void verifyuserisabletoenterusernamevalue() throws IOException {
		
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		

		
	admin = home.adminmoreinfo();
		
		
	
		
		//String valueofusername = Excelutility.readStringData(0, 0, "AdminPage");
		//String valueofpassword = Excelutility.readStringData(0, 1, "AdminPage");
		RandomDataUtility random=new RandomDataUtility();
		
		String valueofusername = random.randomusername();
		String valueofpassword = random.randompassword();
		admin.clicknewbutton().username(valueofusername).password(valueofpassword).usertypedropdown().savebutton();
		
		
		boolean actual=admin.getalerttext();
		System.out.println(actual);
		Assert.assertTrue(actual, Constant.USERISABLETOENTERUSERNAMEERROR);
		
	
	}
	
	@Test(description="user is able to search the newly added username")
	
	public void verifytheuserisabletosearchthenewlyaddedusername() throws IOException {
		
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		
		
		admin = home.adminmoreinfo();
		
		
		
		String searchuser = Excelutility.readStringData(0, 0, "AdminPage");
		
		admin.searchbuttonclick().searchusername(searchuser).searchuserdropdown().Search();
		
		
		boolean actual=admin.gettablecontent();
		System.out.println(actual);
		Assert.assertTrue(actual, Constant.USERISBLETOSEARCHNEWLYADDEDUSERNAMEERROR);		
	}
}
	
		
		
		
		
		
				
				

	
	
		
				
		 
		
		
		
	


