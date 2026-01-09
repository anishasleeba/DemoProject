package testscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Login extends Base{
	//pages package 
	
	@Test
	
	public void credentialsCorrect() {
		String name = "admin";
		String pass = "admin";
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(name);
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(pass);
		WebElement signin = driver.findElement(By.xpath("//button[@type='submit']"));
		signin.click();
	}
	@Test
	
	public void credentialsWrongPassword() {
		String name = "admin";
		String pass = "dfgfdghfh";
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(name);
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(pass);
		WebElement signin = driver.findElement(By.xpath("//button[@type='submit']"));
		signin.click();
	}
	@Test
	
	public void credentialsWrongUsername() {
		String name = "fdgfdghf";
		String pass = "admin";
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(name);
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(pass);
		WebElement signin = driver.findElement(By.xpath("//button[@type='submit']"));
		signin.click();
	}
	@Test
	
	public void credentialsBothWrong() {
		String name = "adfgfdhfgmin";
		String pass = "fghgfh";
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(name);
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(pass);
		WebElement signin = driver.findElement(By.xpath("//button[@type='submit']"));
		signin.click();
	}


}
