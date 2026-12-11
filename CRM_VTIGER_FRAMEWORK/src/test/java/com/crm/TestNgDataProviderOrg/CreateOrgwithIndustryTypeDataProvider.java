package com.crm.TestNgDataProviderOrg;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrgwithIndustryTypeDataProvider {
	
	WebDriver driver = new ChromeDriver();
	WebDriverUtility wlib= new WebDriverUtility();
	JavaUtility jlib= new JavaUtility();
	
	@Test
	public void Login() {
		wlib.waitForPageToLoad(driver);
		
		driver.manage().window().maximize();
		String b=System.getProperty("browser");
		System.out.println(b);
		String env= System.getProperty("env","qa");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://localhost:8888");
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
	}
	
	@Test(dataProvider = "getData",priority=1)
	public void getProductInfo(String Orgname,String Industry,String Type) throws InterruptedException {
	Thread.sleep(2000);
	wlib.waitForPageToLoad(driver);
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(Orgname+jlib.getRandomNum());
	WebElement ele1 = driver.findElement(By.xpath("//select[@name='industry']"));
	wlib.selectByValue(ele1, Industry);
	WebElement ele2 = driver.findElement(By.xpath("//select[@name='accounttype']"));
	wlib.selectByValue(ele2,Type);
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
	
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException{
		ExcelUtility elib = new ExcelUtility();
		int rowcount = elib.getrowCount("OrgTestNgWithIndudtryType")-1;
		Object[][] obj= new Object[rowcount][3];
		for(int i=0;i<rowcount;i++) {
			obj[i][0]=elib.getDataFromExcel("OrgTestNgWithIndudtryType",i+1,0);
			obj[i][1]=elib.getDataFromExcel("OrgTestNgWithIndudtryType",i+1,1);
			obj[i][2]=elib.getDataFromExcel("OrgTestNgWithIndudtryType",i+1,2);
			
		}		
		return obj;
		
	}


}
