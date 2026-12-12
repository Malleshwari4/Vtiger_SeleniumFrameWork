package com.crm.utility.org;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrgWithNametest {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, ParseException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wlib= new WebDriverUtility();
		
		String url=flib.getDataFromPropFile("url");
		String username=flib.getDataFromPropFile("username");
		String password=flib.getDataFromPropFile("password");
		

		String OrgName = elib.getDataFromExcel("Organisation", 1, 2)+jlib.getRandomNum();
		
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
		driver.findElement(By.name("accountname")).sendKeys(OrgName+jlib.getRandomNum());
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		//validation for header
		String Header=driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if(Header.contains(OrgName)) {
			System.out.println("Created Organisation Successfully");
		}else {
			System.out.println("organisation not Created ");
		}
		
		// validation for name
		 String name=driver.findElement(By.id("dtlview_Organization Name")).getText();
		 if(name.contains(OrgName)) {
				System.out.println("Name Added Sussessfully");
			}else {
				System.out.println("organisation not Created ");
			}
		 
		driver.quit();
		
	}

}
