package com.crm.testNg.BaseUtilityContacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateContactsWithNametest extends BaseClass {
	@Test
	public void CreateOrgWithname() throws EncryptedDocumentException, IOException {

		JavaUtility jlib = new JavaUtility();
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wblib = new WebDriverUtility();

		String ContactName = elib.getDataFromExcel("Contacts", 7, 2);

		HomePage hp = new HomePage(driver);
		ContactsPage Cp = new ContactsPage(driver);
		CreatenewContacts cnc = new CreatenewContacts(driver);
		ContactsInfoPage cip = new ContactsInfoPage(driver);

		hp.Contactclick();
		Cp.CreateContactsClick();
		cnc.CreateContact(ContactName);
		cnc.SaveBtn();

		String name = cip.ValidateWithName();
		Assert.assertEquals(name, ContactName);

		driver.quit();
	}

}
