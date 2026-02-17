package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateEmployeeInfoPage {

	WebDriver driver;
	public UpdateEmployeeInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	EmployeeHomePage ehp = new EmployeeHomePage(driver);
	MyProfilePage mpp=new MyProfilePage(driver);
	
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTF;
	
	@FindBy(xpath="//input[@name='contact']")
	private WebElement contactTF;
	
	@FindBy(xpath="//input[@name='address']")
	private WebElement addressTF;
	
	@FindBy(xpath="//button[text()='Submit']")
	private WebElement submitBtn;
	
	@FindBy(xpath="//button[text()='Change Password']")
	private WebElement changePasswordBtn;
	
	@FindBy(xpath="//h2[text()='Update Employee Info']")
	private WebElement updateEmployeeInfoText;
	
	
	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getContactTF() {
		return contactTF;
	}

	public WebElement getAddressTF() {
		return addressTF;
	}

	public WebElement getSubmitBtn() {
		return submitBtn;
	}
	
	
	
	public WebElement getChangePasswordBtn() {
		return changePasswordBtn;
	}
	

	public WebElement getUpdateEmployeeInfoText() {
		return updateEmployeeInfoText;
	}

	public void updateContact(String contactNumber) {
		getContactTF().clear();
		getContactTF().sendKeys(contactNumber);
		getSubmitBtn().click();
		
	}
	
	public void updateAddress(String address) {
		getAddressTF().clear();
		getAddressTF().sendKeys(address);
		getSubmitBtn().click();
		
	}
	
	public void updateEmail(String email) {
		getEmailTF().clear();
		getEmailTF().sendKeys(email);
		getSubmitBtn().click();
	}
	
}
