package org.seleneium.SampleTest.reusable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReUsable {
	
	WebDriver driver;
	public ReUsable(WebDriver driver) 
	{
		this.driver=driver;
	}

	public void waitForElementToVisible(By findBy)
	
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

}
