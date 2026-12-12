package com.crm.testNg.ParameterUtilityOrg;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
@Listeners(com.crm.Listenerutility.ListenerExtentReports.class)
public class CreateOrgwithIndustryAndTypeParameterUtilitytest extends BaseClass {

	@Test
	public void CreateOrg() throws EncryptedDocumentException, IOException {

		HomePage hp = new HomePage(driver);
		OrgPage Op = new OrgPage(driver);
		CreateNewOrgPage cno = new CreateNewOrgPage(driver);
		ExcelUtility elib = new ExcelUtility();
		OrgInfoPage oip = new OrgInfoPage(driver);
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib = new JavaUtility();

		String OrgName = elib.getDataFromExcel("Organisation", 4, 2) + jlib.getRandomNum();
		String Industry = elib.getDataFromExcel("Organisation", 4, 3);
		String Type = elib.getDataFromExcel("Organisation", 4, 4);

		hp.Orgclick();
		Op.CreateOrgClick();
		cno.CreateOrg(OrgName);
		wlib.selectByVisibleText(cno.getIndustry(), Industry);
		wlib.selectByVisibleText(cno.getType(), Type);
		cno.SaveButton();

		String name = oip.validationwithIndustry();

		Assert.assertEquals(name, Industry);
	}

}
