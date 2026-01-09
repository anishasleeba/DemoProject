package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import utilities.FileUploadUtility;
import utilities.WaitUtility;


public class LoginPage {
	@FindBy (xpath="//input[@name='username']") WebElement username ;
	//= driver.findElement(By.xpath("//input[@name='username']"));
	@FindBy (xpath="//input[@name='password']") WebElement password ;
	@FindBy (xpath="//button[@type='submit']") WebElement signin ;
	@FindBy (xpath="//p[text()='Dashboard']") WebElement dashboard;
	public WebDriver driver;
	FileUploadUtility fileuploadutility = new FileUploadUtility();
	WaitUtility waitutility = new WaitUtility();
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);//to initilaize webelements
	}

	public void enterUsername(String username1) {
		username.sendKeys(username1);
	}
	
	public void enterPassword(String password1) {
		password.sendKeys(password1);
	}
	
	public void signinButtonClick() {
		
		waitutility.waitForElementToBeClickable(driver, signin);
		signin.click();	
	}

	public Boolean isDashboardDisplayed() {
		return dashboard.isDisplayed();
	}
	
	public void chooseFile() {
		
		//fileuploadutility.fileUploadUsingSendkeys(webelementname, Constant.IMAGE);
	}

}
