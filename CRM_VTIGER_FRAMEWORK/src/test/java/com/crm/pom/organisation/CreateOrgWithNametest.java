package com.crm.pom.organisation;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrgWithNametest {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");
		String OrgName = elib.getDataFromExcel("Organisation", 1, 2)+jlib.getRandomNum();
				
		//launch browser
		WebDriver driver= new ChromeDriver();		
		wblib.waitForPageToLoad(driver);
		
		//login to application
		driver.get(url);
				
		LoginPage lp= new LoginPage(driver);
		HomePage hp=new HomePage(driver);
		OrgPage Op= new OrgPage(driver);
		CreateNewOrgPage cno=new CreateNewOrgPage(driver);
		OrgInfoPage oip= new OrgInfoPage(driver);
				
		
		lp.LoginApp(username, password);
		hp.Orgclick();
		Op.CreateOrgClick();
		cno.CreateOrg(OrgName); 
		
		String name=oip.validationwithName();
		
		 if(name.contains(OrgName)) {
				System.out.println("Name Added Sussessfully");
			}else {
				System.out.println("Name not Added");
			}
		
		driver.quit();	
	}

}
