package org.seleneium.SampleTest.pageobject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.seleneium.SampleTest.reusable.ReUsable;
import org.testng.annotations.Test;

public class DashBoard extends ReUsable{
	
	WebDriver driver;
	
	public DashBoard(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@aria-label='MAKE A PAYMENT']")
	WebElement paymentbtn;
	
	@FindBy(id="choose_amount_will_first_be_deducted_autoPayMake")
	WebElement enteramount;
	
	@FindBy(xpath="//button[@id='payment_step1']")
	WebElement next1;
	
	@FindBy(xpath="//button[@id='payment_step2']")
	WebElement next2;
	
	@FindBy(xpath="//button[@id='payment_step3']")
	WebElement next3;
	
	@FindBy(xpath="//span[normalize-space()='SUBMIT']")
	WebElement submitbtn;
	
	@FindBy(xpath="//p[@class='p-t-middle text-white font-regular word-break-word']")
	WebElement sucesspayment;
	
	@FindBy(xpath="//button[@aria-label='MY ACCOUNT HOME']")
	WebElement backbtn;
	
	@Test
	public void performPayment(String Amount) throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		paymentbtn.click();
		Thread.sleep(3000);
		enteramount.sendKeys(Amount);
		next1.click();
		next2.click();
		next3.click();
		submitbtn.click();
		Thread.sleep(5000);
		System.out.println(sucesspayment.getText());
		backbtn.click();
		Thread.sleep(5000);
		
	}
	

	@FindBy(xpath="//a[@aria-label='Set up Auto Pay']")
	WebElement autopaylink;
	
	@FindBy(xpath="//div[@class='toggle']")
	WebElement turnON;
	
	@FindBy(xpath="//button[@id='payment_step1']")
	WebElement next4;
	
	@FindBy(xpath="//button[@id='payment_step2']")
	WebElement next5;
	
	@FindBy(xpath="//button[@aria-label='FINISH']")
	WebElement finishbtn;
	
	@Test
	public void setupAutoPay() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		autopaylink.click();
		Thread.sleep(5000);
		turnON.click();
		next4.click();
		next5.click();
		finishbtn.click();
		
	}
	
}
