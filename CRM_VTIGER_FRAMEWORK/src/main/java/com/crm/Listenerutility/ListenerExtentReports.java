package com.crm.Listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.generic.webdriverutility.UtilityClassObject;

public class ListenerExtentReports implements ITestListener ,ISuiteListener {
	public ExtentReports report;
	public ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		System.out.println("---Suite Execution Started-----");
		String date= new Date().toString().replaceAll(" ","_").replaceAll(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReporting/ExtentReport"+date+".html");
		spark.config().setDocumentTitle("Extent Reports");
		spark.config().setReportName("vtiger_Report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS","Window11");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("---Suite Execution Finish-----");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Started");
		test=report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		UtilityClassObject.getTest().log(Status.INFO, "----- Execution Started -------");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Successful");
		UtilityClassObject.getTest().log(Status.PASS, "----- Execution Succesfull -------");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Failed");
		UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
		TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.getDriver();
		String src= ts.getScreenshotAs(OutputType.BASE64);
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(src);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Skipped");
		UtilityClassObject.getTest().log(Status.SKIP, "----- Execution Skipped -------");
	}


}
