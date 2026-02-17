package com.emp.ems.generic.webdriverutility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	public void waitForElementPresent(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void select(WebElement element,String text) {
		Select sel=new Select(element);
		sel.selectByVisibleText(text);	
	}
	
	public void select(WebElement element,int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
		
	}
	
	public void switchToFrame(WebDriver driver,String nameId) {
		driver.switchTo().frame(nameId);
		
	}
	
	public void switchToFrame(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
		
	}
	
	public WebDriver switchToDefaultContent(WebDriver driver) {
		  driver.switchTo().defaultContent();
		  return driver;
	}
	
	public WebDriver switchToParentFrame(WebDriver driver) {
		  driver.switchTo().parentFrame();
		  return driver;
	}
	
	public void switchToAlertAndAcccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public void switchToTabOnUrl(WebDriver driver,String partialUrl) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String windowId : allWindowIds) {
			driver.switchTo().window(windowId);
			if(driver.getCurrentUrl().contains(partialUrl)) {
				break;
			}
		}
	}
		
	
	
		public void switchToTabOnTitle(WebDriver driver,String partialTitle) {
			Set<String> allWindowIds = driver.getWindowHandles();
			for (String windowId : allWindowIds) {
				driver.switchTo().window(windowId);
				if(driver.getTitle().contains(partialTitle)) {
					break;
				}
			}
			
		}	
		
		public void scrollToElement(WebDriver driver,WebElement element) {
			Actions action =new Actions(driver);
			action.scrollToElement(element).perform();
		}
		
		public void mouseHover(WebDriver driver,WebElement element) {
			Actions action=new Actions(driver);
			action.moveToElement(element).perform();
		}

}
