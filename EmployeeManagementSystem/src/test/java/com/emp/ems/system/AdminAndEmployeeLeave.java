package com.emp.ems.system;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.AdminHomePage;
import com.emp.ems.objectrepository.AdminLoginPage;
import com.emp.ems.objectrepository.ApplyLeaveFormPage;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.EmployeeLeavePage;
import com.emp.ems.objectrepository.LoginPage;

public class AdminAndEmployeeLeave extends BaseClass{

	@DataProvider
	public Object[][] LeaveDetails() throws EncryptedDocumentException, IOException{
		int row=eLib.getLastRowIndex("applyLeaveAndVerify");
		int noOfColumns = eLib.getNoOfColumns("applyLeaveAndVerify");
		Object[][] obj=new Object[row][noOfColumns];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < noOfColumns; j++) {
				obj [i][j]=eLib.getDataFromExcel("applyLeaveAndVerify", i+1, j);
			}
			
		}
		return obj;
	}
	
	@Test(dataProvider = "LeaveDetails",groups="high")
	public void applyLeaveAndApprove(String reason,String startDate,String endDate ) throws IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getApplyLeaveLink().click();
		ApplyLeaveFormPage alfp=new ApplyLeaveFormPage(driver);
		String leaveReason=reason+jLib.getRandomNumber();
		alfp.applyLeave(leaveReason, startDate, endDate);
		String actstatus = driver.findElement(By.xpath("//td[text()='"+leaveReason+"']/following-sibling::td")).getText();
		Assert.assertEquals(actstatus, "Pending");
		ehp.logout();
		LoginPage lp=new LoginPage(driver);
		lp.getAdminLoginLnk().click();
		AdminLoginPage alp=new AdminLoginPage(driver);
		String adminEmail = fLib.getDataFromPropertiesFile("adminEmail");
		String adminPassword = fLib.getDataFromPropertiesFile("adminPassword");
		alp.adminLogin(adminEmail, adminPassword);
		AdminHomePage ahp=new AdminHomePage(driver);
		ahp.getEmployeeLeaveLink().click();
		EmployeeLeavePage elep=new EmployeeLeavePage(driver);
		elep.approveLeaveByReason(leaveReason);
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText(), "Are you sure you want to Approve the request?");
		wdLib.switchToAlertAndAcccept(driver);
		Assert.assertEquals(elep.leaveStatus(leaveReason), "Approved");
	}
}
