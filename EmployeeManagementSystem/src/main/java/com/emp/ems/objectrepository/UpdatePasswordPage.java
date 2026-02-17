package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdatePasswordPage {

	WebDriver driver;
	public UpdatePasswordPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='oldpass']")
	private WebElement oldPassword;
	
	@FindBy(xpath="//input[@name='newpass']")
	private WebElement newPassword;
	
	@FindBy(xpath="//button[text()='Submit']")
	private WebElement submitBtn;
	public WebElement getOldPassword() {
		return oldPassword;
	}

	public WebElement getNewPassword() {
		return newPassword;
	}

	public WebElement getSubmitBtn() {
		return submitBtn;
	}
	
	
	public void updatepassword(String oldPassword,String newPassword) {
		getOldPassword().sendKeys(oldPassword);
		getNewPassword().sendKeys(newPassword);
		getSubmitBtn().click();
	}
}
