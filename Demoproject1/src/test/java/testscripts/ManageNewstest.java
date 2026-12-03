package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageNewspage;
import utilities.ExcelUtility;

public class ManageNewstest extends Base{

	@Test
	public void AlertPresent() throws IOException {
		
		String name = ExcelUtility.getStringData(1, 0, "LoginPage");
		String pass = ExcelUtility.getStringData(1, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(getDriver());
		loginpage.enterUsername(name);
		loginpage.enterPassword(pass);
		loginpage.signinButtonClick();
		
		ManageNewspage managenewspage = new ManageNewspage(getDriver());
		managenewspage.clickManageNews();
		managenewspage.clickNewNews();
		managenewspage.enterMessage();
		managenewspage.clickSavebutton();
		Boolean bool = managenewspage.checkAlert();
		Assert.assertTrue(bool,"by giving new mews ,alert not present");
	}
	
	
}
