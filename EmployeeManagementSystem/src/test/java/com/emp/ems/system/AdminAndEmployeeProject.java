package com.emp.ems.system;

import java.io.IOException;
import java.nio.channels.spi.AsynchronousChannelProvider;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.AdminHomePage;
import com.emp.ems.objectrepository.AdminLoginPage;
import com.emp.ems.objectrepository.AssignProjectPage;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.EmployeeLoginPage;
import com.emp.ems.objectrepository.LoginPage;

public class AdminAndEmployeeProject extends BaseClass{

	
	@DataProvider
	public Object[][] projectDetails() throws EncryptedDocumentException, IOException{
		int row=eLib.getLastRowIndex("assignProject");
		int noOfColumns = eLib.getNoOfColumns("assignProject");
		Object[][] obj=new Object[row][noOfColumns];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < noOfColumns; j++) {
				obj [i][j]=eLib.getDataFromExcel("assignProject", i+1, j);
			}
			
		}
		return obj;
	}
	@Test(dataProvider = "projectDetails",groups="high")
	public void createProjectInAdminAndVerifyInEmployee(String empId,String projectName,String dueDate) throws IOException {
		EmployeeHomePage ehp= new EmployeeHomePage(driver);
		ehp.logout();
		LoginPage lp=new LoginPage(driver);
		lp.getAdminLoginLnk().click();
		AdminLoginPage alp=new AdminLoginPage(driver);
		String adminEmail = fLib.getDataFromPropertiesFile("adminEmail");
		String adminPassword = fLib.getDataFromPropertiesFile("adminPassword");
		alp.adminLogin(adminEmail, adminPassword);
		AdminHomePage ahp=new AdminHomePage(driver);
		ahp.getAssignProjectLink().click();
		AssignProjectPage app=new AssignProjectPage(driver);
		String projName=projectName+jLib.getRandomNumber();
		app.assignProject(empId,projName , dueDate);
		Assert.assertEquals(driver.getTitle().contains("Project Status"), true);
		ahp.getLogoutLink().click();
		lp.getEmpLoginLnk().click();
		EmployeeLoginPage elp=new EmployeeLoginPage(driver);
		String email = fLib.getDataFromPropertiesFile("email");
		String password = fLib.getDataFromPropertiesFile("password");	
		elp.employeeLogin(email, password);
		ehp.getMyProjectsLink().click();
		Assert.assertEquals(driver.findElement(By.xpath("//td[text()='"+projName+"']")).isDisplayed(), true);
	}
}
