package com.crm.utility.contact;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrgtest {
	public static void main(String[] args) throws IOException {

		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib= new WebDriverUtility();

		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");	

		String ContactName =elib.getDataFromExcel("Contacts",7, 2);
		String OrgName =  elib.getDataFromExcel("Contacts",7, 3);

		// launch browser
		WebDriver driver = new ChromeDriver();
		wlib.waitForPageToLoad(driver);

		// login to application
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();

		// Create Organisation
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(ContactName );

		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
		
		 wlib.switchToOnUrl(driver,"module=Accounts");
		 driver.findElement(By.name("search_text")).sendKeys(OrgName);
		 driver.findElement(By.name("search")).click();
		 driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
		
		 wlib.switchToOnUrl(driver, "module=Contacts");
		 

		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// validation for header
		String Header = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if (Header.contains(ContactName)) {
			System.out.println("Created Contact Successfully");
		} else {
			System.out.println("Contact not Created ");
		}

		// validation for Org
		String name = driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).getText();
		if (name.contains(OrgName)) {
			System.out.println("OrgName Added Sussessfully");
		} else {
			System.out.println("OrgName not Added ");
		}
		driver.quit();

	}

}
