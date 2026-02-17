package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AssignProjectPage {

WebDriver driver;
	
	public AssignProjectPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//input[@name='eid']")
	private WebElement employeeIdTF;
	
	@FindBy(xpath="//input[@name='pname']")
	private WebElement projNameTF;
	
	@FindBy(xpath="//input[@name='duedate']")
	private WebElement dueDateTF;
	
	@FindBy(xpath="//button[text()='Assign']")
	private WebElement assignBtn;

	public WebElement getEmployeeIdTF() {
		return employeeIdTF;
	}

	public WebElement getProjNameTF() {
		return projNameTF;
	}

	public WebElement getDueDateTF() {
		return dueDateTF;
	}

	public WebElement getAssignBtn() {
		return assignBtn;
	}
	
	public void assignProject(String empId, String projectName,String dueDate) {
		getEmployeeIdTF().sendKeys(empId);
		getProjNameTF().sendKeys(projectName);
		getDueDateTF().sendKeys(dueDate);
		getAssignBtn().click();
	}
}
