package com.crm.pom.contacts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithSupportDatetest {
public static void main(String[] args) throws IOException, InterruptedException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");
		String ContactName =elib.getDataFromExcel("Contacts",7, 2);
		String OrgName =  elib.getDataFromExcel("Contacts",7, 3);
		
		//launch browser
		WebDriver driver= new ChromeDriver();		
		wblib.waitForPageToLoad(driver);
		
		//login to application
		driver.get(url);
				
		LoginPage lp= new LoginPage(driver);
		HomePage hp=new HomePage(driver);
		ContactsPage Cp= new ContactsPage(driver);
		CreatenewContacts cnc=new CreatenewContacts(driver);
		ContactsInfoPage cip= new ContactsInfoPage(driver);
				
		
		lp.LoginApp(username, password);
		hp.Contactclick();
		Cp.CreateContactsClick();
		String AddDate= jlib.getSystemdateYYYYMMDD();
		String dataReq=jlib.getReqDateYYYYMMDD(30);
		cnc.CreateOrgwithdate(ContactName, AddDate, dataReq); 
		cnc.SaveBtn();
		
		String Suppdate=cip.validateSupportdate();
		
		 if(Suppdate.contains(AddDate)) {
				System.out.println("Suppdate Added Sussessfully");
			}else {
				System.out.println("Suppdate not Added");
			}
		
		driver.quit();	
	}

}
