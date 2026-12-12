package com.crm.testNg.BaseUtilityContacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateContactWithOrgtest extends BaseClass {
	@Test
	public void CreateContactsWithOrg() throws EncryptedDocumentException, IOException {

		JavaUtility jlib = new JavaUtility();
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wblib = new WebDriverUtility();

		String ContactName = elib.getDataFromExcel("Contacts", 7, 2);
		String OrgName = elib.getDataFromExcel("Contacts", 7, 3);

		HomePage hp = new HomePage(driver);
		ContactsPage Cp = new ContactsPage(driver);
		CreatenewContacts cnc = new CreatenewContacts(driver);
		ContactsInfoPage cip = new ContactsInfoPage(driver);

		hp.Contactclick();
		Cp.CreateContactsClick();
		cnc.CreateContactWithOrg(ContactName);
		wblib.switchToOnUrl(driver, "module=Accounts");
		driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).click();
		wblib.switchToOnUrl(driver, "module=Contacts");
		cnc.SaveBtn();

		String name = driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).getText();

		Assert.assertEquals(name, OrgName);

		driver.quit();
	}

}
