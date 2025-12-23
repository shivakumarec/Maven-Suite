package org.seleneium.SampleTest;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.seleneium.SampleTest.pageobject.DashBoard;
import org.seleneium.SampleTest.pageobject.LoginPage;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;

@Test
public class MakeAPayment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("http://illnqw2092:12050/");
		driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		
		
		//Login Page
		LoginPage loginpage = new LoginPage(driver);
		loginpage.performLogin("100000090", "100000090", "123456");
		
		//MakeAPayment 
		DashBoard dashboard = new DashBoard(driver);
		dashboard.performPayment("2000");
				
		//Setup Auto pay
		dashboard.setupAutoPay();
	
		
		
		
		

	}

}
