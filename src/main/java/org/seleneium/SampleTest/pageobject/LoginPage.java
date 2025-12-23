package org.seleneium.SampleTest.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.seleneium.SampleTest.reusable.ReUsable;

public class LoginPage extends ReUsable {
	
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//span[text()='Log In']")
	WebElement loginlink;
	
	@FindBy(id="name")
	WebElement name;
	

	@FindBy(id="password")
	WebElement password;
	

	@FindBy(id="login_btn")
	WebElement loginbtn;
	
	@FindBy(xpath="//a[@aria-label='SEND CODE']")
	WebElement sendcode;
	
	@FindBy(id="passcode")
	WebElement passcode;
	
	@FindBy(xpath="//a[@aria-label='CONTINUE']")
	WebElement continuebtn;
	
	public void performLogin(String Username, String Userpassword, String OTP) throws InterruptedException
	{
		loginlink.click();
		Thread.sleep(2000);
		name.sendKeys(Username);
		password.sendKeys(Userpassword);
		loginbtn.click();
		Thread.sleep(5000);
		sendcode.click();
		Thread.sleep(2000);
		passcode.sendKeys(OTP);
		continuebtn.click();
		Thread.sleep(5000);
		
	}
	
	
}
