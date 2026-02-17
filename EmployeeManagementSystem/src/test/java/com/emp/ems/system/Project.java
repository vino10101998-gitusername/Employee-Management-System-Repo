package com.emp.ems.system;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.EmployeeHomePage;

public class Project extends BaseClass{

	@DataProvider
	public Object[][] projectNames() throws EncryptedDocumentException, IOException{
		int row=eLib.getLastRowIndex("project");
		int noOfColumns = eLib.getNoOfColumns("project");
		Object[][] obj=new Object[row][noOfColumns];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < noOfColumns; j++) {
				obj [i][j]=eLib.getDataFromExcel("project", i+1, j);
			}
			
		}
		return obj;
	}
	
	@DataProvider
	public Object[][] projectDueDates() throws EncryptedDocumentException, IOException{
		int row=eLib.getLastRowIndex("ProjectDueDate");
		int noOfColumns = eLib.getNoOfColumns("ProjectDueDate");
		Object[][] obj=new Object[row][noOfColumns];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < noOfColumns; j++) {
				obj [i][j]=eLib.getDataFromExcel("ProjectDueDate", i+1, j);
			}
			
		}
		return obj;
	}
	
	@Test(dataProvider = "projectNames",groups="high")
	public void submitDueProject(String projectName) {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getMyProjectsLink().click();
		WebElement element = driver.findElement(By.xpath("//td[text()='"+projectName+"']/following-sibling::td[4]"));
		if(element.getText().equals("Due")) {
			driver.findElement(By.xpath("//td[text()='"+projectName+"']/following-sibling::td[5]")).click();
		}
		Assert.assertEquals(driver.findElement(By.xpath("//td[text()='"+projectName+"']/following-sibling::td[4]")).getText().equals("Submitted"), true);
	}
	
	@Test(dataProvider = "projectDueDates",groups="high")
	public void checkDueDateAndSubmit(String dueDate) {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getMyProjectsLink().click();
		
		List<WebElement> elements = driver.findElements(By.xpath("//td[text()='"+dueDate+"']"));
		for (WebElement element : elements) {
			String status = driver.findElement(By.xpath("//td[text()='"+dueDate+"']/following-sibling::td[3]")).getText();
			if(status.equals("Due")) {
				driver.findElement(By.xpath("//td[text()='"+dueDate+"']/following-sibling::td[4]")).click();
			}
		}
	}
	
	
}
