package com.comcast.crm.BaseUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.crm.generic.databaseutility.databaseUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class BaseClass {

	protected  WebDriver driver;
	databaseUtility dlib = new databaseUtility();
	FileUtility flib= new FileUtility();
	WebDriverUtility wlib = new WebDriverUtility();

	@BeforeSuite(alwaysRun = true)
	public void ConfigBS() {
		dlib.getConnection();
		System.out.println("======connect to databse========");

	}

	@BeforeClass(alwaysRun = true)
	public void ConfigBC() throws IOException {		

		    System.out.println("Before Class Started");

		    String BROWSER = flib.getDataFromPropFile("browser");

		    System.out.println("Browser from properties: " + BROWSER);

		    if(BROWSER.equals("chrome")) {
		        driver = new ChromeDriver();
		    }
		    else if(BROWSER.equals("firefox")) {
		        driver = new FirefoxDriver();
		    }
		    else if(BROWSER.equals("edge")) {
		        driver = new EdgeDriver();
		    }
		    else {
		        driver = new ChromeDriver();
		    }

		    System.out.println("Browser Launched Successfully");
		}
	

	@BeforeMethod(alwaysRun = true)
	public void ConfigBM() throws IOException {
		String url= flib.getDataFromPropFile("url");
		String username= flib.getDataFromPropFile("username");
		String password= flib.getDataFromPropFile("password");
		driver.get(url);
		wlib.waitForPageToLoad(driver);
		driver.manage().window().maximize();
		LoginPage lp= new LoginPage(driver);lp.LoginApp(username, password);
		System.out.println("===========login to application=========");
	}

	@AfterMethod(alwaysRun = true)
	public void ConfigAM() throws InterruptedException {
//		driver.close();
		System.out.println("=======Logout the application=========");
		
	}
	
	@AfterClass(alwaysRun = true)
	public void ConfigAC() {
		driver.quit();
		System.out.println("=========Close the browser=========");
	}
	
	@AfterSuite(alwaysRun = true)
	public void ConfigAS() throws SQLException {
		System.out.println("=====After Suite Executed========");
		dlib.closeDbConnection();		
		
	}
	
}
