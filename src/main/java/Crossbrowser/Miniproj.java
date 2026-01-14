package Crossbrowser;

import javax.management.ConstructorParameters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import TestNg.BeforeMethod;
import TestNg.BeforeTest;
import TestNg.Edgedriver;
import TestNg.Test;
import TestNg.test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Miniproj {
	WebDriver driver;
	@BeforeTest
	@ConstructorParameters("browser")
	public void start(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new Edgedriver;
			
		}
		else {
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
	}
	@BeforeMethod
	public void run() {
		driver.get("https://admissions.saintgits.org/");
		
	}
	  @test
	    public void a() {
		String expectedTitle="instagram";
		String actualTitle=driver.getTitle();
		assert.asserNotEquals(acualTitle,expectedTile,"page title doesn't match");
		
		
	}
	   
	    public void b() {
		boolean logo=driver.findElement(By.xpath("//div[@class='boxBg']"));
		Assert.assertTrue(logo,"logo is not displayed");
	}
	    public void c() {
		WebElement element =driver.findElement(By.xpath("//input[@name='name']"));
		Assert.asserNull(element,"element is not null");
		
	}
	    public void d() {
			test=extent.createTest(" buttontest");
			String buttontext=driver.findElement(By.xpath("//button[@id='registerBtn']")).getText();
			Assert.assertEquals(buttontext,"register");
		}
	    public void e() {
	    	WebElement drop=driver.findElement(By.xpath("//select[@name='state_id']"));
	    	drop .selectByindex(4);
	    }
		

	
	


}
	
	
