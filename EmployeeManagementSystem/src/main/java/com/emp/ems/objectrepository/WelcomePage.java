package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	WebDriver driver;
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[text()='HOME']")
	private WebElement homeLnk;
	
	@FindBy(xpath="//a[text()='CONTACT']")
	private WebElement contactLnk;
	
	@FindBy(xpath="//a[text()='LOG IN']")
	private WebElement loginLnk;
	public WebElement getHomeLnk() {
		return homeLnk;
	}

	public WebElement getContactLnk() {
		return contactLnk;
	}

	public WebElement getLoginLnk() {
		return loginLnk;
	}
	
	
	
}
