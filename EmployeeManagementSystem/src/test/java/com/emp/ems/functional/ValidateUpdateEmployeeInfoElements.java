package com.emp.ems.functional;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.emp.ems.basetest.BaseClass;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.MyProfilePage;
import com.emp.ems.objectrepository.UpdateEmployeeInfoPage;

public class ValidateUpdateEmployeeInfoElements extends BaseClass {

	@Test(groups="high")
	public void validateEmailTF() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		ueip.getEmailTF().clear();
		Assert.assertEquals(ueip.getEmailTF().getAttribute("value"), "");
		String email = eLib.getDataFromExcel("updateProfile", 1, 2);
		ueip.getEmailTF().sendKeys(email);
		//System.out.println(ueip.getEmailTF().getAttribute("value"));
		Assert.assertEquals(ueip.getEmailTF().getAttribute("value"), email);


	}
	
	@Test(groups="low")
	public void validateContactTF() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		ueip.getContactTF().clear();
		Assert.assertEquals(ueip.getContactTF().getAttribute("value"), "");
		String contact = eLib.getDataFromExcel("updateProfile", 1, 0);
		ueip.getContactTF().sendKeys(contact);
		//System.out.println(ueip.getEmailTF().getAttribute("value"));
		Assert.assertEquals(ueip.getContactTF().getAttribute("value"), contact);


	}
	
	@Test(groups="low")
	public void validateAddressTF() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		ueip.getAddressTF().clear();
		Assert.assertEquals(ueip.getAddressTF().getAttribute("value"), "");
		String address = eLib.getDataFromExcel("updateProfile", 1, 1);
		ueip.getAddressTF().sendKeys(address);
		//System.out.println(ueip.getEmailTF().getAttribute("value"));
		Assert.assertEquals(ueip.getAddressTF().getAttribute("value"), address);

	}
	
	@Test(groups="high")
	public void validateSubmitButton() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		ueip.getSubmitBtn().click();
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText().contains("Succesfully Updated"), true);
		alert.accept();
	}

	
}
