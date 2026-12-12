package com.crm.TestNgDataProviderContacts;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateContactsWithNametest {

	WebDriver driver = new ChromeDriver();
	WebDriverUtility wlib = new WebDriverUtility();
	JavaUtility jlib = new JavaUtility();

	@Test
	public void Login() {
		wlib.waitForPageToLoad(driver);

		driver.manage().window().maximize();
		driver.get("http://localhost:8888");
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
	}

	@Test(dataProvider = "getData",priority = 1)
	public void CreateContactsWithName(String ContactName) {
		wlib.waitForPageToLoad(driver);
		// Create Organisation
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(ContactName + jlib.getRandomNum());
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// validation for header
		String Header = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();

		Assert.assertTrue(Header.contains(ContactName));
	}

	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		ExcelUtility elib = new ExcelUtility();
		int rowcount = elib.getrowCount("ContactswithName") - 1;
		Object[][] obj = new Object[rowcount][1];
		for (int i = 0; i < rowcount; i++) {
			obj[i][0] = elib.getDataFromExcel("ContactswithName", i + 1, 0);
		}
		return obj;
	}

}
