package StepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	
WebDriver driver;
	
	 @Before
	    public void setUp() {
	        // Option 1: Using system property (your path may differ)
		   WebDriverManager.chromedriver().setup();

	        // Option 2: WebDriverManager (preferred)
	        // WebDriverManager.chromedriver().setup();

	         driver = new ChromeDriver();
	        driver.manage().window().maximize();
	       
	 
	 }
	 

	@Given("Launch the URl and land to login page")
	public void loginpage()
	{
        driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		driver.navigate().to("http://illnqw2092:12050/");
		driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		driver.findElement(By.xpath("//span[text()='Log In']")).click();
	}
	
	@When("^logged with (.+) and (.+)$")
	public void enter(String username, String password)
	{
		driver.findElement(By.id("name")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
	}
	
	@And("Click on login button")
	public void button() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		driver.findElement(By.id("login_btn")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@aria-label='SEND CODE']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("passcode")).sendKeys("123456");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@aria-label='CONTINUE']")).click();
		Thread.sleep(5000);

	}
	
	@Then("I should see the dashboard")
	public void dashboard()
	{
		System.out.println(driver.getTitle());
	}
	
	// Shop Accessory 
	
	@And("Click on managedevice link")
	public void manageDevice() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		driver.findElement(By.cssSelector("a[aria-label='Manage devices']")).click();
		Thread.sleep(5000);
	}
	
	@And("^Click on Shop Accessories link and select the (.+)$")
	public void accessoryLink(String accessoryname) throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.xpath("//a[@id='shop-accessories']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='searchByDevice_2']")).sendKeys(accessoryname);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='flex-column result-box']")));
		driver.findElement(By.cssSelector("div[class='flex-column result-box']")).click();
		//driver.findElement(By.cssSelector("a[aria-label^='Apple® Watch Series 8, 41mm, M/L Band']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='View']")).click();
		Thread.sleep(5000);
	}
	
	@Then("Click on continue and reach to the cart")
	public void addToCart() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		driver.findElement(By.cssSelector("button[aria-label^='ADD TO CART']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@aria-label='OKAY']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[aria-label^='CONTINUE']")).click();
		Thread.sleep(10000);
	}
	
	@And("Continue from checkout provide contact info and payment deatils")
	public void checkout() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		driver.findElement(By.cssSelector("button[aria-label^='CHECKOUT']")).click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("button[aria-label^='CONTINUE']")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//a[@id='electronic_continue_electronic_signature']")).click();
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.cssSelector("button[aria-label^='CONTINUE']")).click();
		Thread.sleep(10000);
	}
	
	@And("Reach to order summar and validate you order details")
	public void orderSummary() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,2000)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='terms']")));
		driver.findElement(By.xpath("//input[@id='terms']")).click();
		driver.findElement(By.cssSelector("button[aria-label^='PLACE ORDER']")).click();
		Thread.sleep(5000);
	}
	
	@Then("Get the order number and print in the console")
	public void confirmation()
	{
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
		System.out.println(driver.findElement(By.xpath("//h1[@class='order-success-heading1']")).getText());
		System.out.println(driver.findElement(By.xpath("//label[@class='order-success-heading2']")).getText());
	}
	 }

