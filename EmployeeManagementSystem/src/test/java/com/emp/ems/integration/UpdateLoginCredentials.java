package com.emp.ems.integration;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.MyProfilePage;
import com.emp.ems.objectrepository.UpdateEmployeeInfoPage;
import com.emp.ems.objectrepository.UpdatePasswordPage;

public class UpdateLoginCredentials extends BaseClass {

	@Test(groups="medium")
	public void updateEmail() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		String email = eLib.getDataFromExcel("updateProfile", 1, 2);
		ueip.updateEmail(email);
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText().contains("Succesfully Updated"), true);
		alert.accept();
		Assert.assertEquals(mpp.getEmailTF().getAttribute("value"), email);
	}
	
	@Test(groups="medium")
	public void updatePassword() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		String newPassword = eLib.getDataFromExcel("updateProfile", 1, 3);
		ueip.getChangePasswordBtn().click();
		UpdatePasswordPage upp=new UpdatePasswordPage(driver);
		upp.updatepassword(fLib.getDataFromPropertiesFile("password"), newPassword);
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText().contains("Password Updated"), true);
		alert.accept();
	}
}
