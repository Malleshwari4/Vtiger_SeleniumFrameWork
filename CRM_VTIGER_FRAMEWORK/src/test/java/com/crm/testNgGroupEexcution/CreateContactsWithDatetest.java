package com.crm.testNgGroupEexcution;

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
public class CreateContactsWithDatetest  extends BaseClass{
	JavaUtility jlib = new JavaUtility();
	FileUtility flib = new FileUtility();
	ExcelUtility elib = new ExcelUtility();
	WebDriverUtility wblib = new WebDriverUtility();

	@Test(groups = "regression testing")

	public void CreateContactsWithDate() throws IOException {

		String ContactName = elib.getDataFromExcel("Contacts", 7, 2);

		wblib.waitForPageToLoad(driver);

		HomePage hp = new HomePage(driver);
		ContactsPage Cp = new ContactsPage(driver);
		CreatenewContacts cnc = new CreatenewContacts(driver);
		ContactsInfoPage cip = new ContactsInfoPage(driver);

		hp.Contactclick();
		Cp.CreateContactsClick();
		String AddDate = jlib.getSystemdateYYYYMMDD();
		String dataReq = jlib.getReqDateYYYYMMDD(30);
		cnc.CreateOrgwithdate(ContactName, AddDate, dataReq);
		cnc.SaveBtn();

		String Suppdate = cip.validateSupportdate();

		Assert.assertEquals(Suppdate, AddDate);

	}
	

}
