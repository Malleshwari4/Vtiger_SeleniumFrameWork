package com.crm.pom.organisation;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrgwithPhoneNotest {
	public static void main(String[] args) throws IOException {
		
	
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");
		
		int randomint=jlib.getRandomNum();
		
		String OrgName = elib.getDataFromExcel("Organisation",7,2)+ randomint;
		String PhNo = elib.getDataFromExcel("Organisation",7,3);
				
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
		cno.CreateOrg(OrgName,PhNo); 
		
		String Phone=oip.validationwithPhone();
		
		 if(Phone.contains(PhNo)) {
				System.out.println("Phno Added Sussessfully");
			}else {
				System.out.println("Phno not Added");
			}
		
		driver.quit();	
	}
		
		
	}


