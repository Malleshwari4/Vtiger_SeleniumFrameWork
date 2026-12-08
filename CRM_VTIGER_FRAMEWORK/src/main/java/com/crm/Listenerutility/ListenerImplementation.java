package com.crm.Listenerutility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerImplementation implements ITestListener ,ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		System.out.println("---Suite Execution Started-----");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("---Suite Execution Finish-----");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Successful");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" :Execution Skipped");
	}

}
