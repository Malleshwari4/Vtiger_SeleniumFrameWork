package com.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.google.protobuf.TextFormat.ParseException;

public class CreateOrgwithIndustryAndTypetest {	
	
		public static void main(String[] args) throws IOException {
			
			FileInputStream fobj= new FileInputStream("src/main/resources/commondata.properties");
			Properties pobj=new Properties();
			pobj.load(fobj);
			String url=pobj.getProperty("url");
			String username=pobj.getProperty("username");
			String password=pobj.getProperty("password");
			
			
			Random random =new Random();
			int randomint=random.nextInt(1000);
			
			FileInputStream fis = new FileInputStream("./TestData/DDTExcel.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh = wb.getSheet("Organisation");
			String OrgName = sh.getRow(4).getCell(2).getStringCellValue();
			String Industry = sh.getRow(4).getCell(3).getStringCellValue();
			String Type = sh.getRow(4).getCell(4).getStringCellValue();
			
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
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(OrgName+randomint);
			Select sl= new Select(driver.findElement(By.name("industry")));
			sl.selectByValue(Industry);
			Select sl1= new Select(driver.findElement(By.name("accounttype")));
			sl1.selectByValue(Type);
			
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			//validation for header
			String Header=driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
			if(Header.contains(OrgName)) {
				System.out.println("Created Organisation Successfully");
			}else {
				System.out.println("organisation not Created ");
			}
			
			// validation for Industy
			 String industy_Name=driver.findElement(By.id("dtlview_Industry")).getText();
			 if(industy_Name.contains(OrgName)) {
					System.out.println("industry Added Sussessfully");
				}else {
					System.out.println("industry not Created ");
				}
			 String type_name=driver.findElement(By.id("dtlview_Type")).getText();
			 if(industy_Name.contains(OrgName)) {
					System.out.println("type Added Sussessfully");
				}else {
					System.out.println("type not Created ");
				}
			 
			driver.quit();
		}
		}







