package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminHomePage {

	WebDriver driver;
	
	public AdminHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[text()='Assign Project']")
	private WebElement assignProjectLink;
	
	@FindBy(xpath="//a[text()='Project Status']")
	private WebElement projectStatusLink;
	
	@FindBy(xpath="//a[text()='Employee Leave']")
	private WebElement employeeLeaveLink;
	
	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logoutLink;

	public WebElement getAssignProjectLink() {
		return assignProjectLink;
	}

	public WebElement getProjectStatusLink() {
		return projectStatusLink;
	}

	public WebElement getEmployeeLeaveLink() {
		return employeeLeaveLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}
	
	
}
