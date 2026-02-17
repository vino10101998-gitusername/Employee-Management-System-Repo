package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;


	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	WelcomePage wp= new WelcomePage(driver);
	
	@FindBy(xpath="//a[text()='HOME']")
	private WebElement homeLnk;
	
	@FindBy(xpath="//a[text()='Employee Login']")
	private WebElement empLoginLnk;
	
	@FindBy(xpath="//a[text()='Admin Login']")
	private WebElement adminLoginLnk;
	
	public WebElement getHomeLnk() {
		return homeLnk;
	}

	public WebElement getEmpLoginLnk() {
		return empLoginLnk;
	}

	public WebElement getAdminLoginLnk() {
		return adminLoginLnk;
	}
	
	public void navigateToEmployeeLogin() {
		wp.getLoginLnk().click();
		//getEmpLoginLnk().click();
	}
	
	public void navigateToAdminLogin() {
		wp.getLoginLnk().click();
		getAdminLoginLnk().click();
	}
	
}
