package com.crm.TestNgDataProviderOrg;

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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateOrgWithNameDataProvidertest {

	WebDriver driver = new ChromeDriver();
	WebDriverUtility wlib= new WebDriverUtility();
	JavaUtility jlib= new JavaUtility();
	
	@Test
	public void Login() {
		wlib.waitForPageToLoad(driver);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://localhost:8888");
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
	}
	
	@Test(dataProvider = "getData",priority=1)
	public void getProductInfo(String Orgname) throws InterruptedException {
	Thread.sleep(2000);
	wlib.waitForPageToLoad(driver);
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(Orgname+jlib.getRandomNum());	
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
	
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException{
		ExcelUtility elib = new ExcelUtility();
		int rowcount = elib.getrowCount("OrgTestNgWithName") - 1;
		Object[][] obj= new Object[rowcount][1];
		for(int i=0;i<rowcount;i++) {
			obj[i][0]=elib.getDataFromExcel("OrgTestNgWithName",i+1,0);
			
		}		
		return obj;
		
	}
}
