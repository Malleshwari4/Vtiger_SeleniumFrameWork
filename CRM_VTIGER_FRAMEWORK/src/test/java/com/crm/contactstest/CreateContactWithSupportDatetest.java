package com.crm.contactstest;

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

public class CreateContactWithSupportDatetest {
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
		Sheet sh = wb.getSheet("Contacts");
		String ContactName = sh.getRow(1).getCell(2).getStringCellValue();
		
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
		driver.findElement(By.name("lastname")).sendKeys(ContactName+randomint);
		
		Date dd=new Date();
	    SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	    String AddDate= sdf.format(dd);
	    
	    Calendar cal= sdf.getCalendar();
	    cal.add(Calendar.DAY_OF_MONTH,30);
	    String dataReq=sdf.format(cal.getTime());
	    
	    driver.findElement(By.name("support_start_date")).clear();
	    driver.findElement(By.name("support_start_date")).sendKeys(AddDate);
	    
	    driver.findElement(By.name("support_end_date")).clear();
	    driver.findElement(By.name("support_end_date")).sendKeys(dataReq);
	    
	    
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
		
	}

}
