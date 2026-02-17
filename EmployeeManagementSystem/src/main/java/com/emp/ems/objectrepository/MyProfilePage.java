package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyProfilePage {

	WebDriver driver;
	public MyProfilePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='firstName']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@name='lastName']")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTF;
	
	@FindBy(xpath="//input[@name='birthday']")
	private WebElement DOB;
	
	@FindBy(xpath="//input[@name='gender']")
	private WebElement gender;
	
	@FindBy(xpath="//input[@name='contact']")
	private WebElement contact;
	
	@FindBy(xpath="//input[@name='address']")
	private WebElement address;
	
	@FindBy(xpath="//input[@name='dept']")
	private WebElement dept;
	
	@FindBy(xpath="//input[@name='degree']")
	private WebElement degree;
	
	@FindBy(xpath="//p[contains(text(),'Salary')]/following-sibling::input")
	private WebElement salary;
	
	@FindBy(xpath="//button[text()='Update Info']")
	private WebElement updateInfoBtn;
	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getDOB() {
		return DOB;
	}

	public WebElement getGender() {
		return gender;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getDept() {
		return dept;
	}

	public WebElement getDegree() {
		return degree;
	}

	public WebElement getSalary() {
		return salary;
	}

	public WebElement getUpdateInfoBtn() {
		return updateInfoBtn;
	}
	
	
}
