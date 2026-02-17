package com.emp.ems.functional;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.EmployeeHomePage;

public class VerifyEmployeeHomePageElements extends BaseClass{

	@Test(groups="medium")
	public void myProfileLink() {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getMyProfileLink().click();
		String actCssValue = ehp.getMyProfileLink().getCssValue("background-color");
		Assert.assertEquals(actCssValue, "rgba(255, 0, 0, 1)");
		

	}
	
	@Test(groups="high")
	public void myProjectsLink() {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getMyProjectsLink().click();
		String actCssValue = ehp.getMyProjectsLink().getCssValue("background-color");
		Assert.assertEquals(actCssValue, "rgba(255, 0, 0, 1)");
		
	}
	
	@Test(groups="high")
	public void applyLeaveLink() {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getApplyLeaveLink().click();
		String actCssValue = ehp.getApplyLeaveLink().getCssValue("background-color");
		Assert.assertEquals(actCssValue, "rgba(255, 0, 0, 1)");
		
	}
	
	@Test(groups="high")
	public void logoutLink() {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		ehp.getLogoutLink().click();
		Assert.assertEquals(driver.getCurrentUrl().contains("elogin"),true);
		
	}
	
}
