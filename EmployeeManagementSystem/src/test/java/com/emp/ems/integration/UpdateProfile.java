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

public class UpdateProfile extends BaseClass{
	
	

	@Test(groups="medium")
	public void updateContact() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		
		/*try {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
		System.out.println("Alert is present and accepted");
		}catch(Exception e) {
			System.out.println("Alert is not present");
		}*/
		
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		String contact = eLib.getDataFromExcel("updateProfile", 1, 0);
		ueip.updateContact(contact);
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText().contains("Succesfully Updated"), true);
		alert.accept();
		Assert.assertEquals(mpp.getContact().getAttribute("value"), contact);
		
	}
	
	@Test(groups="medium")
	public void updateAddress() throws EncryptedDocumentException, IOException {
		EmployeeHomePage ehp = new EmployeeHomePage(driver);
		MyProfilePage mpp=new MyProfilePage(driver);
		UpdateEmployeeInfoPage ueip=new UpdateEmployeeInfoPage(driver);
		ehp.getMyProfileLink().click();
		mpp.getUpdateInfoBtn().click();
		String address = eLib.getDataFromExcel("updateProfile", 1, 1);
		ueip.updateAddress(address);
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText().contains("Succesfully Updated"), true);
		alert.accept();
		Assert.assertEquals(mpp.getAddress().getAttribute("value"), address);
		
	}
	
		
	
}
