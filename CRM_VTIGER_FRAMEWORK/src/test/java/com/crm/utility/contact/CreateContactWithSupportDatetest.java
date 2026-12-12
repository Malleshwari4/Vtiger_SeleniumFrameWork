package com.crm.utility.contact;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSupportDatetest {
	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		JavaUtility jlib=new JavaUtility();

		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");	
	
		String ContactName =elib.getDataFromExcel("Contacts",1,2);
		
		
		//launch browser
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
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
		
	    String AddDate= jlib.getSystemdateYYYYMMDD();		    
	    
	    driver.findElement(By.name("support_start_date")).clear();
	    driver.findElement(By.name("support_start_date")).sendKeys(AddDate);
	    
	    String dataReq=jlib.getReqDateYYYYMMDD(30);
	    
	    driver.findElement(By.name("support_end_date")).clear();
	    driver.findElement(By.name("support_end_date")).sendKeys(dataReq);
	    Thread.sleep(2000);
	    
	    
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
				
		//validation for header
		String Header=driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if(Header.contains(ContactName)) {
			System.out.println("Created Contact Successfully");
		}else {
			System.out.println("Contact not Created ");
			}
				
		// validation for support_start_date
		 String name=driver.findElement(By.id("dtlview_Support Start Date")).getText();
		 if(name.contains(AddDate)) {
				System.out.println("support_start_date Added Sussessfully");
			}else {
				System.out.println("support_start_date not Added ");
			}
		 driver.quit();
		
	}

}
