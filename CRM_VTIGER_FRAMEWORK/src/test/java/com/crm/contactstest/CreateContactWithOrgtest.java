package com.crm.contactstest;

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

public class CreateContactWithOrgtest {
	public static void main(String[] args) throws IOException {

		FileInputStream fobj = new FileInputStream("src/main/resources/commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fobj);

		String url = pobj.getProperty("url");
		String username = pobj.getProperty("username");
		String password = pobj.getProperty("password");

		Random random = new Random();
		int randomint = random.nextInt(1000);

		FileInputStream fis = new FileInputStream("./TestData/DDTExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Contacts");
		String ContactName = sh.getRow(7).getCell(2).getStringCellValue();
		String OrgName = sh.getRow(7).getCell(3).getStringCellValue();

		// launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// login to application
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();

		// Create Organisation
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(ContactName + randomint);

		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
		 Set<String> ids=driver.getWindowHandles();
		 Iterator<String> it= ids.iterator();
		 while(it.hasNext()) {
			 String windowId= it.next();
			 driver.switchTo().window(windowId);
			 String acturl=driver.getCurrentUrl();
			 if(acturl.contains("module=Accounts")) {
				 break;
			 }
			}
		 driver.findElement(By.name("search_text")).sendKeys(OrgName);
		 driver.findElement(By.name("search")).click();
		 driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
		 
		 Set<String> id=driver.getWindowHandles();
		 Iterator<String> it1= id.iterator();
		 while(it1.hasNext()) {
			 String windowId1= it1.next();
			 driver.switchTo().window(windowId1);
			 String mainurl=driver.getCurrentUrl();
			 if(mainurl.contains("module=Contacts")) {
				 break;
			 }
			}
		 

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
