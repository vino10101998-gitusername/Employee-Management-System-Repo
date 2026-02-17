package com.emp.ems.objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class EmployeeLeavePage {

    WebDriver driver;
	
	public EmployeeLeavePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void approveLeaveByReason(String reason) {
		
		driver.findElement(By.xpath("//td[text()='"+reason+"']/following-sibling::td[2]/descendant::a[text()='Approve']")).click();
	}
	
	public String leaveStatus(String reason) {
		String status = driver.findElement(By.xpath("//td[text()='"+reason+"']/following-sibling::td[1]")).getText();
		return status;
	}
}
