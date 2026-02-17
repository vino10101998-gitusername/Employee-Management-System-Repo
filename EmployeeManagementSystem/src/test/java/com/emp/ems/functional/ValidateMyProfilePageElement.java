package com.emp.ems.functional;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.MyProfilePage;
import com.emp.ems.objectrepository.UpdateEmployeeInfoPage;

public class ValidateMyProfilePageElement extends BaseClass {

	@Test(groups = "medium")
	public void validateUpdateInfoBtn() {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		Assert.assertEquals(ueip.getUpdateEmployeeInfoText().isDisplayed(), true);
		
	}
}
