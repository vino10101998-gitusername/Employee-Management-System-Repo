package com.emp.ems.basetest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.emp.ems.generic.fileutility.ExcelUtility;
import com.emp.ems.generic.fileutility.FileUtility;
import com.emp.ems.generic.webdriverutility.JavaUtility;
import com.emp.ems.generic.webdriverutility.UtilityClassObject;
import com.emp.ems.generic.webdriverutility.WebDriverUtility;
import com.emp.ems.objectrepository.EmployeeHomePage;
import com.emp.ems.objectrepository.EmployeeLoginPage;
import com.emp.ems.objectrepository.LoginPage;
import com.emp.ems.objectrepository.WelcomePage;

public class BaseClass {

	public FileUtility fLib=new FileUtility();
	public ExcelUtility eLib=new ExcelUtility();
	public JavaUtility jLib=new JavaUtility();
	public WebDriverUtility wdLib=new WebDriverUtility();
	
	public WebDriver driver;
	public static WebDriver sdriver;
	
	
	
	@BeforeSuite(groups= {"high","medium","low"})
	public void configBS() {
		System.out.println("====Connect to DB,report config====");
			
	}
	
	/*@Parameters("BROWSER")
	@BeforeClass(groups= {"high","medium","low"})                                          //launch browser
	public void configBC(String browser) throws IOException {
		String BROWSER = browser;
		if(BROWSER.equals("chrome")){
			ChromeOptions options = new ChromeOptions();

			// create a fresh profile every time
			//options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-save-password-bubble");

			// disable password services
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);

			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			ChromeOptions options = new ChromeOptions();

			// create a fresh profile every time
			//options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-save-password-bubble");

			// disable password services
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);

			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		}
		UtilityClassObject.setDriver(driver);
		sdriver=driver;
	}*/
	/*@BeforeClass(groups= {"high","medium","low"})                                          //launch browser
	public void configBC() throws IOException {
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		if(BROWSER.equals("chrome")){
			ChromeOptions options = new ChromeOptions();

			// create a fresh profile every time
			//options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-save-password-bubble");

			// disable password services
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);

			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			ChromeOptions options = new ChromeOptions();

			// create a fresh profile every time
			//options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-save-password-bubble");

			// disable password services
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);

			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		}
		UtilityClassObject.setDriver(driver);
		sdriver=driver;
	}*/
	@Parameters("BROWSER")
	@BeforeClass(groups = {"high","medium","low"})
	public void configBC(@Optional("") String browser) throws IOException {

	    String BROWSER;
	    if (browser != null && !browser.trim().isEmpty()) {
	        // If passed from XML
	        BROWSER = browser;
	    } else {
	        // If not passed, read from properties file
	        BROWSER = fLib.getDataFromPropertiesFile("browser");
	    }
	    if (BROWSER.equalsIgnoreCase("chrome")) {
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");
	        driver = new ChromeDriver(options);
	    } else if (BROWSER.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	    } else if (BROWSER.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	    } else {
	        driver = new ChromeDriver();
	    }

	    UtilityClassObject.setDriver(driver);
	    sdriver = driver;
	}

	
	@BeforeMethod(groups= {"high","medium","low"})
	public void configBM() throws Throwable {
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME=fLib.getDataFromPropertiesFile("email");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
		driver.get(URL);
		wdLib.waitForPageToLoad(driver);
		driver.manage().window().maximize();
		WelcomePage wp= new WelcomePage(driver);
		LoginPage lp=new LoginPage(driver);
		EmployeeLoginPage elp=new EmployeeLoginPage(driver);
		wp.getLoginLnk().click();
		lp.getEmpLoginLnk().click();
		elp.employeeLogin(USERNAME, PASSWORD);
	}
	
	
	@AfterMethod(groups= {"high","medium","low"})
	public void configAM() {
		EmployeeHomePage ehp= new EmployeeHomePage(driver);
		ehp.logout();
	}
	
	@AfterClass(groups= {"high","medium","low"})                                        //close the browser
	public void configAC() {
		driver.quit();
	}
	
	@AfterSuite	(groups= {"high","medium","low"})
	public void configAS() {
		System.out.println("====close DB, report backup====");
	}
}
