package com.emp.ems.objectrepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeeHomePage {

	WebDriver driver;
	
	public EmployeeHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[text()='My Profile']")
	private WebElement myProfileLink;
	
	@FindBy(xpath="//a[text()='My Projects']")
	private WebElement myProjectsLink;
	
	@FindBy(xpath="//a[text()='Apply Leave']")
	private WebElement applyLeaveLink;
	
	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logoutLink;
	
	@FindBy(xpath="//h2[text()='Empolyee Leaderboard ']/following-sibling::table[1]")
	private WebElement empLeaderBoardTable;
	
	@FindBy(xpath="//h2[text()='Due Projects']/following-sibling::table[1]")
	private WebElement dueProjectsTable;
	
	@FindBy(xpath="//h2[text()='Salary Status']/following-sibling::table[1]")
	private WebElement salaryStatusTable;
	
	@FindBy(xpath="//h2[text()='Leave Satus']/following-sibling::table[1]")
	private WebElement leaveStatusTable;
	

	public WebElement getMyProfileLink() {
		return myProfileLink;
	}

	public WebElement getMyProjectsLink() {
		return myProjectsLink;
	}

	public WebElement getApplyLeaveLink() {
		return applyLeaveLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}
	
	public void logout() {
		getLogoutLink().click();
	}

	public WebElement getEmpLeaderBoardTable() {
		return empLeaderBoardTable;
	}

	public WebElement getDueProjectsTable() {
		return dueProjectsTable;
	}

	public WebElement getSalaryStatusTable() {
		return salaryStatusTable;
	}

	public WebElement getLeaveStatusTable() {
		return leaveStatusTable;
	}
	
	public int sizeOfEmpLeaderBoardTable() {
		List<WebElement> elements = driver.findElements(By.xpath("//h2[text()='Empolyee Leaderboard ']/following-sibling::table[1]/descendant::tr"));
		int size=elements.size();
		return size;
	}
	
	public int sizeOfLeaveStatusTable() {
		List<WebElement> elements = driver.findElements(By.xpath("//h2[text()='Leave Satus']/following-sibling::table[1]/descendant::tr"));
		int size=elements.size();
		return size;
	}
	
	public int sizeOfDueProjectsTable() {
		List<WebElement> elements = driver.findElements(By.xpath("//h2[text()='Due Projects']/following-sibling::table[1]/descendant::tr"));
		int size=elements.size();
		return size;
	}
	
	public int sizeOfSlaryStatusTable() {
		List<WebElement> elements = driver.findElements(By.xpath("//h2[text()='Salary Status']/following-sibling::table[1]/descendant::tr"));
		int size=elements.size();
		return size;
	}
	
	
}
