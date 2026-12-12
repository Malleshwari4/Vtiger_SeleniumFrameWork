package com.crm.testNg.ParameterUtilityOrg;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.BaseUtility.parameterExecution;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;
@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateOrgwithPhoneNoTestNgParameterUtilitytest extends parameterExecution {
	@Test
	public void CreateOrg() throws EncryptedDocumentException, IOException {
		

		HomePage hp = new HomePage(driver);
		OrgPage Op = new OrgPage(driver);
		CreateNewOrgPage cno = new CreateNewOrgPage(driver);
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();	
		OrgInfoPage oip = new OrgInfoPage(driver);

		String OrgName = elib.getDataFromExcel("Organisation",7,2)+ jlib.getRandomNum();
		String PhNo = elib.getDataFromExcel("Organisation",7,3);
		
		hp.Orgclick();
		Op.CreateOrgClick();
		cno.CreateOrg(OrgName,PhNo);
		cno.SaveButton();

		String name = oip.validationwithPhone();

		Assert.assertEquals(name,PhNo);
	}


}
