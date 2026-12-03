package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

	@Test(groups = { "regression" }, description = "test to check valid credentials", retryAnalyzer = retry.Retry.class)
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException {

		// String name = "admin";
		// String pass = "dfgfdghd";
		String name = ExcelUtility.getStringData(1, 0, "LoginPage");
		String pass = ExcelUtility.getStringData(1, 1, "LoginPage");
		System.out.println(name + pass);
		//LoginPage loginpage = new LoginPage(driver);
		LoginPage loginpage = new LoginPage(getDriver());
		loginpage.enterUsername(name);
		loginpage.enterPassword(pass);
		loginpage.signinButtonClick();
		Boolean homepage = loginpage.isDashboardDisplayed();
		System.out.println(homepage);
		Assert.assertTrue(homepage,"by giving valid credentials,home page not load");
	}

	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidPassword() throws IOException {

		// String name = "admin";
		// String pass = "dfgfdghd";
		String name = ExcelUtility.getStringData(2, 0, "LoginPage");
		String pass = ExcelUtility.getStringData(2, 1, "LoginPage");
		//LoginPage loginpage = new LoginPage(driver);
				LoginPage loginpage = new LoginPage(getDriver());

		loginpage.enterUsername(name);
		loginpage.enterPassword(pass);
		loginpage.signinButtonClick();
//		Boolean homepage = loginpage.isDashboardDisplayed();
//		System.out.println(homepage);
//		Assert.assertTrue(homepage,"by giving valid credentials,home page not load");
	}

	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidUsername() throws IOException {

		// String name = "admin";
		// String pass = "dfgfdghd";
		String name = ExcelUtility.getStringData(3, 0, "LoginPage");
		String pass = ExcelUtility.getStringData(3, 1, "LoginPage");
		//LoginPage loginpage = new LoginPage(driver);
				LoginPage loginpage = new LoginPage(getDriver());
		loginpage.enterUsername(name);
		loginpage.enterPassword(pass);
		loginpage.signinButtonClick();
	}

	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidCredentials() throws IOException {

		// String name = "admin";
		// String pass = "dfgfdghd";
		String name = ExcelUtility.getStringData(4, 0, "LoginPage");
		String pass = ExcelUtility.getStringData(4, 1, "LoginPage");
		//LoginPage loginpage = new LoginPage(driver);
				LoginPage loginpage = new LoginPage(getDriver());
		loginpage.enterUsername(name);
		loginpage.enterPassword(pass);
		loginpage.signinButtonClick();
	}

}
