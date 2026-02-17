package com.emp.ems.listenerutility;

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
import com.emp.ems.basetest.BaseClass;
import com.emp.ems.generic.webdriverutility.UtilityClassObject;

public class ListenerImplementationClass implements ISuiteListener,ITestListener {

	public static ExtentReports report;
	public static ExtentTest test;

	public void onStart(ISuite suite) {
		System.out.println("Report configuration");
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/ExecutionReport"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("EMS report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("Browser", "Chrome-100");
	}
	
	public void onFinish(ISuite suite) {
		System.out.println("Report backup");
		report.flush();

	}
	
	public void onTestStart(ITestResult result) {
		System.out.println("===="+result.getMethod().getMethodName()+"==START==");
		test=report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);

	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("===="+result.getMethod().getMethodName()+"==SUCCESS==");

	}
	
	public void onTestFailure(ITestResult result) {
		
		String testName = result.getMethod().getMethodName();
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath,testName+"_"+time );
		test.log(Status.FAIL, result.getMethod().getMethodName()+"====Failed===");
		
		
	}
}
