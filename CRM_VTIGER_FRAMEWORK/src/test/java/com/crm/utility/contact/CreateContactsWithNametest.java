package com.crm.utility.contact;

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

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactsWithNametest {

	public static void main(String[] args) throws IOException {
		//Create Object 
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib= new WebDriverUtility();
		
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");	
		
		String ContactName = elib.getDataFromExcel("Contacts", 1,2);
		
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
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(ContactName+jlib.getRandomNum());
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
				
		//validation for header
		String Header=driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if(Header.contains(ContactName)) {
			System.out.println("Created Contact Successfully");
		}else {
			System.out.println("Contact not Created ");
			}
				
		// validation for name
		 String name=driver.findElement(By.id("dtlview_Last Name")).getText();
		 if(name.contains(ContactName)) {
				System.out.println("Name Added Sussessfully");
			}else {
				System.out.println("contact not Created ");
			}
		 driver.quit();
				
	}

}
