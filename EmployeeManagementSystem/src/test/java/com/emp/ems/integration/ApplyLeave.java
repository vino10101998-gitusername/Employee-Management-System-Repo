package com.emp.ems.integration;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.ApplyLeaveFormPage;
import com.emp.ems.objectrepository.EmployeeHomePage;

public class ApplyLeave extends BaseClass{
	
	@DataProvider
	public Object[][] leaveDetails() throws EncryptedDocumentException, IOException{
		int row=eLib.getLastRowIndex("applyLeave");
		int noOfColumns = eLib.getNoOfColumns("applyLeave");
		Object[][] obj=new Object[row][noOfColumns];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < noOfColumns; j++) {
				obj [i][j]=eLib.getDataFromExcel("applyLeave", i+1, j);
			}
			
		}
		return obj;
	}

	@Test(dataProvider = "leaveDetails",groups="high")
	public void applyLeave(String reason,String startDate,String endDate ) {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getApplyLeaveLink().click();
		ApplyLeaveFormPage alfp=new ApplyLeaveFormPage(driver);
		String leaveReason=reason+jLib.getRandomNumber();
		alfp.applyLeave(leaveReason, startDate, endDate);
		String actstatus = driver.findElement(By.xpath("//td[text()='"+leaveReason+"']/following-sibling::td")).getText();
		Assert.assertEquals(actstatus, "Pending");
	}
	
	@Test(groups="low")
	public void applyLeaveandVerifyStartDate() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getApplyLeaveLink().click();
		ApplyLeaveFormPage alfp=new ApplyLeaveFormPage(driver);
		String reason = eLib.getDataFromExcel("applyLeave", 1, 0)+jLib.getRandomNumber();
		String startDate = eLib.getDataFromExcel("applyLeave", 1, 1);
		String endDate = eLib.getDataFromExcel("applyLeave", 1, 2);
		alfp.applyLeave(reason, startDate, endDate);
		String actStartDate = driver.findElement(By.xpath("//td[text()='"+reason+"']/preceding-sibling::td")).getText();
		Assert.assertEquals(actStartDate, startDate);
	}
	
	@Test(groups="low")
	public void applyLeaveandVerifyEndDate() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getApplyLeaveLink().click();
		ApplyLeaveFormPage alfp=new ApplyLeaveFormPage(driver);
		String reason = eLib.getDataFromExcel("applyLeave", 1, 0)+jLib.getRandomNumber();
		String startDate = eLib.getDataFromExcel("applyLeave", 1, 1);
		String endDate = eLib.getDataFromExcel("applyLeave", 1, 2);
		alfp.applyLeave(reason, startDate, endDate);
		String actEndDate = driver.findElement(By.xpath("//td[text()='"+reason+"']/preceding-sibling::td[2]")).getText();
		Assert.assertEquals(actEndDate, endDate);
	}
	
}
