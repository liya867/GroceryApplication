package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.Excelutility;
import utilities.RandomDataUtility;

public class ManageContactTest extends BaseClass {
	HomePage home;
	ManageContactPage manage;
	
	
	@Test(description="user is able to click on the manage contact button")
	public void verifyuserisabletoclickonthemanagemanagecontactbutton() throws IOException {
		
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		
		manage = home.managemoreinfo();
	
		RandomDataUtility random = new RandomDataUtility();
		
		String valueofphonenumber = random.randomMobileNumber();
		String valueofaddress = Excelutility.readStringData(0, 1, "ManageContact");
		manage.actionbutton().phonenumber(valueofphonenumber).address(valueofaddress).updatebutton();
		//assertion applying
		boolean actual=manage.getcrossbutton();
		System.out.println(actual);
		Assert.assertTrue(actual, Constant.USERISABLETOADDPHONENUMBERANDADDRESS);
		
		

}
}
