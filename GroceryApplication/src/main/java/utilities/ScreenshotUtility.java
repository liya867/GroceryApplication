package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler; 

public class ScreenshotUtility {
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException { // method created >> driver passes >> failed test case name store cheyan failedtestcase variale passed. variable for ethu testcase annoo fail akkunnaee aaa failed test case method name store cheyan

		TakesScreenshot scrShot = (TakesScreenshot) driver;  // TakeScreenshot for the capture the screenshot
		// casting = interfacename bracketsnnu ullil koduthittuu drivennae purathu kodukkunnathinnae
		
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE); // screenshot to copy the screenshot temporally

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); // SimpleDateFormat call cheyunna time we will get the current date time sceconds store cheyan annu timestamp

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");// System.getProperty, user.dir call cheyunna timeill project local path fetch chyum. OutputScreenShot enna folder koodi create cheyum
		if (!f1.exists()) {

		f1.mkdirs(); // if file aviade create aeillanjil mkdirs call cheyunnunduu.
		}
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp // System.getProperty("user.dir") + "//outputScreenShot//" same as above then a failedtestcase variablenameill failed testcase method name. ethu screenshot first eduthae ethannu second vannaee ennokkae ariyan.
		+ ".png";
		
		File finalDestination = new File(destination); //finalDestination file created
		FileHandler.copy(screenShot, finalDestination); // screenshot stored to finalDestination from temporary folder
		}

}
