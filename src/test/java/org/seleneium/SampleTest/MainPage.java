package org.seleneium.SampleTest;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.seleneium.SampleTest.pageobject.DeviceGallery;
import org.seleneium.SampleTest.pageobject.PlanGallery;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Test
public class MainPage {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Home Page
		driver.navigate().to("http://illnqw2092:12050/");
		driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		driver.findElement(By.cssSelector("a[aria-label^='Phones']")).click();
		Thread.sleep(5000);
		
		// Device Gallery - view the device details and add to cart
		DeviceGallery devicegallery = new DeviceGallery(driver);
		devicegallery.SelectDevice("Apple® iPhone® SE (3rd Gen) - Midnight 64GB", "98584");
		

		//Allocate number, select plan, decline DP, skip accessory
		PlanGallery plangallery = new PlanGallery (driver);
		plangallery.SelectPlan();
	

	}

}
