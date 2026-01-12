package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class ManageNewspage {
	

	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']") WebElement manageNews;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/news/add']") WebElement newNews;
	@FindBy(xpath="//textarea[@id='news']") WebElement enterNews;
	@FindBy(xpath="//button[@name='create']") WebElement savebutton;
	@FindBy(xpath="//h5[text()=' Alert!']") WebElement alertMessage;
	
	public WebDriver driver;
	WaitUtility waitutility = new WaitUtility();

	public ManageNewspage(WebDriver driver) {	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickManageNews() {
		waitutility.waitForElementToBeClickable(driver, manageNews);
		manageNews.click();
	}
	public void clickNewNews() {
		newNews.click();	
	}
	
	public void enterMessage() {
		enterNews.sendKeys("To check alert");
	}
	public void clickSavebutton() {
		savebutton.click();
	}
	
	public boolean checkAlert() {
		String alert= alertMessage.getText();
		System.out.println(alert);
		return alert.contains("Alert!");
	}
	
	
	
}
