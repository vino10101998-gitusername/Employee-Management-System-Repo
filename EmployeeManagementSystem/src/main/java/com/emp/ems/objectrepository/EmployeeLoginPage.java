package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeeLoginPage {

	WebDriver driver;
	public String emailver;
	public EmployeeLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	LoginPage lp=new LoginPage(driver);
	
	@FindBy(xpath="//input[@name='mailuid']")
	private WebElement emailTF;
	
	@FindBy(xpath="//input[@name='pwd']")
	private WebElement passwordTF;
	
	@FindBy(xpath="//input[@name='login-submit']")
	private WebElement loginBtn;
	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void employeeLogin(String email,String password) {
		emailTF.sendKeys(email);
		passwordTF.sendKeys(password);
		loginBtn.click();
	}
	
	
}
