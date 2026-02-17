package com.emp.ems.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.emp.ems.generic.webdriverutility.JavaUtility;

public class ApplyLeaveFormPage {

	JavaUtility jLib =new JavaUtility();
	WebDriver driver;
	public ApplyLeaveFormPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='reason']")
	private WebElement reasonTF;
	
	@FindBy(xpath="//input[@name='start']")
	private WebElement startDate;
	
	@FindBy(xpath="//input[@name='end']")
	private WebElement endDate;
	
	@FindBy(xpath="//button[text()='Submit']")
	private WebElement submitBtn;
	public WebElement getReasonTF() {
		return reasonTF;
	}

	public WebElement getStartDate() {
		return startDate;
	}

	public WebElement getEndDate() {
		return endDate;
	}

	public WebElement getSubmitBtn() {
		return submitBtn;
	}
	
	public void applyLeave(String reason,String startDate, String endDate) {
		getReasonTF().sendKeys(reason);
		//String start = jLib.convertStringDateIntoStringRemovingSpecialCharacters(startDate);
		//String end = jLib.convertStringDateIntoStringRemovingSpecialCharacters(endDate);
		//getStartDate().sendKeys(start);
		//getEndDate().sendKeys(end);
		getStartDate().sendKeys(startDate);
		getEndDate().sendKeys(endDate);
		getSubmitBtn().click();
	}
}
