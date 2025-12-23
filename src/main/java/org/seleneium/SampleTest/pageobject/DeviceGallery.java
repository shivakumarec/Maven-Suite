package org.seleneium.SampleTest.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.seleneium.SampleTest.reusable.ReUsable;

public class DeviceGallery extends ReUsable {
	
	WebDriver driver;
	
	public DeviceGallery(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="(//input[@id='searchByDevice_1'])[1]")
	WebElement devicename;
	
	By product = By.cssSelector("a[aria-label^='Apple® iPhone® SE (3rd Gen) - Midnight 64GB_View_Details']");
	
	@FindBy(css="div[class='flex-column result-box']")
	WebElement selectdevice;
	
	@FindBy(css="a[aria-label^='Apple® iPhone® SE (3rd Gen) - Midnight 64GB_View_Details']")
	WebElement viewdevice;
	
	@FindBy(css="button[aria-label^='ADD TO CART']")
	WebElement addtocart;
	
	@FindBy(id="zip-code")
	WebElement zipcode;
	
	@FindBy(css="button[aria-label^='CONTINUE']")
	WebElement continue1;
	
	@FindBy(id="keep_my_device")
	WebElement keepmydevice;
	
	@FindBy(css="button[aria-label^='CONTINUE']")
	WebElement continue2;
	
	

	public void SelectDevice(String device, String zip) throws InterruptedException
	
	{
		devicename.sendKeys(device);
		//waitForElementToVisible(product);
		selectdevice.click();
		Thread.sleep(3000);
		viewdevice.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		addtocart.click();
		zipcode.sendKeys(zip);
		Thread.sleep(3000);
		continue1.click();
		Thread.sleep(3000);
		keepmydevice.click();
		continue2.click();
		Thread.sleep(3000);
		
	}

}
