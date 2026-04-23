package DataProviderDemoPackage;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	WebDriver driver;
	WebDriverWait mywait;
	Alert myalert;
	
	@BeforeClass
	void launchApp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1, dataProvider="logindata")
	
	void testLogin(String uid, String pwd) throws InterruptedException {
		WebElement username = mywait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//input[@placeholder='Username']"))));
		username.sendKeys(uid);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(5000);
		myalert = mywait.until(ExpectedConditions.alertIsPresent());
		
		driver.switchTo().alert();
		myalert.dismiss();
		
	}
	
	@Test(priority=2)
	void testHomepage() {
		WebElement dashboard = mywait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']"))));
		boolean loginstatus = dashboard.isDisplayed();
		Assert.assertEquals(loginstatus,true);
	}
	
	@AfterClass
	void testLogout() {
		
		driver.quit();
	}
	
	
	@DataProvider(name="logindata")
	Object[][] loginData(){
		Object data[][] = {
				{"Admin123","admin123"},
				{"Admin1234","adassdasdmi"},
				
				
		};
		
		return data;
		
		
	}
}
