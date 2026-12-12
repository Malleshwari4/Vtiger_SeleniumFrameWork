package com.crm.utility.org;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrgwithPhoneNotest {
	public static void main(String[] args) throws IOException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wlib= new WebDriverUtility();
	
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");
		
		int randomint=jlib.getRandomNum();
		
		String OrgName = elib.getDataFromExcel("Organisation",7,2)+ randomint;
		String PhNo = elib.getDataFromExcel("Organisation",7,3);
				
		//launch browser
		WebDriver driver= new ChromeDriver();
		wlib.waitForPageToLoad(driver);
		
		//login to application
		driver.get(url);
		driver.manage().window().maximize();		
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
		
		//Create Organisation
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		driver.findElement(By.name("accountname")).sendKeys(OrgName);
		driver.findElement(By.id("phone")).sendKeys(PhNo);
		
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		//validation for header
		String Header=driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if(Header.contains(OrgName)) {
			System.out.println("Created Organisation Successfully");
		}else {
			System.out.println("organisation not Created ");
		}
		
		// validation for phone_No
		 String phone_No=driver.findElement(By.id("dtlview_Phone")).getText();
		 if(phone_No.contains(PhNo)){
				System.out.println("phone_No Added Sussessfully");
			}else {
				System.out.println("phone_No not Added ");
			}
		 driver.quit();
	}

}
