package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.Excelutility;
import utilities.RandomDataUtility;

public class ManageNewsTest extends BaseClass {
	HomePage home;
	ManageNewsPage news;
	
	
	@Test(description="user is able to enter news content")
	
	public void verifyuserisabletoenternewscontent() throws IOException {
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
	
		news = home.managenewsmoreinfo();
	
		String newscontent = Excelutility.readStringData(0, 0, "ManageNews");
		news.clicknewbutton().Enternewscontent(newscontent).clicksavebutton();
		
		
		boolean actual = news.getsearchednews();
		System.out.println(actual);
		Assert.assertTrue(actual, Constant.USERISABLETOADDNEWSCONTENTERROR);
		
	}
	
	
	@Test
	public void verifyuserisabletosearchthenewlyaddednews() throws IOException {
		String usernamevalue = Excelutility.readStringData(0, 0, "LoginPage");
		String passwordvalue = Excelutility.readStringData(0, 1, "LoginPage");
		LoginPage login = new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home = login.clicklogin();
		
		news = home.managenewsmoreinfo();
		
		
		String searchnewscontent = Excelutility.readStringData(0, 0, "ManageNews");
		
		ManageNewsPage news = new ManageNewsPage(driver);
		news.clicksearchbutton().searchalreadyaddednew(searchnewscontent).clicksearchbuttonofsearchfeild();
		
		//assertion applying
		boolean actual=news.getsearchtablecontent();
		System.out.println(actual);
		Assert.assertTrue(actual, Constant.USERISABLETOSEARCHTHENEWLYADDEDNEWSERROR);
		
		
		
	}

}
