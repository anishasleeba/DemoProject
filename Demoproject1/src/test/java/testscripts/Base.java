package testscripts;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.WaitUtility;



//2 types of assertions soft and hard -> for hard assertion after failure it stops immediately and throws error 
//for soft even after failure test continues
//soft assertion - soft assert classes object is created and access methods in it. we have to give assert all at the end it is mandatory only then we will get to know which all passed/failed
//hard assertion - use assert class, assert class has a lot of methods

public class Base {

	//public WebDriver driver;
	FileInputStream fileinputstream;
	Properties properties;
	 private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	    public WebDriver getDriver() {
	        return driver.get();
	    }
	
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void initialiseBrowser(String browser) throws Exception {
		try {
			properties = new Properties();
			fileinputstream=new FileInputStream(Constant.FILEINPUTSTREAM);
			properties.load(fileinputstream);
		}
		catch(Exception e){
			System.out.println(e);
		}
		if(browser.equalsIgnoreCase("chrome")) {
			
			//driver = new ChromeDriver();
			 driver.set(new ChromeDriver());
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			
			//driver = new FirefoxDriver();
			driver.set(new FirefoxDriver());
			

		}
		else {
			throw new Exception ("Invalid browser");
		}
		
//		driver.get(properties.getProperty("url"));
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT))	;
//		driver.manage().window().maximize();
		getDriver().get(properties.getProperty("url"));
		getDriver().manage().window().maximize();
	}
	@AfterMethod(alwaysRun = true)
	public void close() {
		// driver.close(); -> close current tab
		//driver.quit(); // --> close all tabs
		 getDriver().quit();
	        driver.remove();
	}

	

}
