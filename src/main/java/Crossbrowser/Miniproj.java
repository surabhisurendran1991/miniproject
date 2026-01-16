package Crossbrowser;

import java.time.Duration;

import javax.management.ConstructorParameters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Parameters;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Miniproj {
	WebDriver driver;
	@org.testng.annotations.BeforeTest
	@Parameters("browser")
	public void start(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			
		}
		else {
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
	}
	@org.testng.annotations.BeforeMethod
	public void run() {
		driver.get("https://www.stylight.com/Home-Living/");
		
	}
	  @org.testng.annotations.Test(priority = 0)
	    public void a() {
		String expectedTitle="instagram";
		String actualTitle=driver.getTitle();
		Assert.assertNotEquals(actualTitle, expectedTitle,"page title doesn't match");
		
		
	}
	   @org.testng.annotations.Test(priority = 1)
	    public void b() {
		boolean logo=driver.findElement(By.xpath("//a[@class='navigation__logo']")).isDisplayed();
		Assert.assertTrue(logo,"logo is not displayed");
	}
	   @org.testng.annotations.Test(priority = 2)
	    public void c() {
		WebElement element =driver.findElement(By.xpath("//input[@type='search']"));
		Assert.assertNull(element,"element is not null");
		
	}
	   @org.testng.annotations.Test(priority = 3)
	    public void d() {
			
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));

			WebElement a=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='search']")));
			a.sendKeys("phones");
			driver.findElement(By.xpath("//input[@type='search']")).submit();
			}

	   @org.testng.annotations.Test(priority = 4)
	    public void e() {
		   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));

			WebElement e=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@fetchpriority='high']")));
			e.click();

	   
	    	
	    }
		

	@AfterTest
	public void stop() 
	{
		driver.quit();
	}
	
	


}
	
	
