package org.seleneium.SampleTest.pageobject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.seleneium.SampleTest.reusable.ReUsable;

public class PlanGallery extends ReUsable {
	
	WebDriver driver;
	
	public PlanGallery(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="radio_allocateNewNumber_1")
	WebElement number;
	
	@FindBy(css="button[aria-label^='CONTINUE']")
	WebElement continue3;
	
	@FindBy(xpath="//button[@aria-label='select this plan Consumer Unlimited Evolved 3.0 Even Better $20']")
	WebElement selectpaln;
	
	@FindBy(css="button[aria-label^='DECLINE']")
	WebElement decline;
	
	@FindBy(css="button[class^='popup-close']")
	WebElement close;
	
	@FindBy(css="button[aria-label^='DECLINE']")
	WebElement decline1;
	
	@FindBy(css="button[aria-label^='CONTINUE']")
	WebElement continue4;
	
	
	public void SelectPlan() throws InterruptedException
	{
		number.click();
		continue3.click();
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		selectpaln.click();
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,800)");
		Thread.sleep(2000);
		decline.click();
		close.click();
		decline1.click();
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,500)");
		continue4.click();
	}

}
