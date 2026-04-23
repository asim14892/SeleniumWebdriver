package ListenersDemo;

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

public class TestListeners {
	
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
	
	@Test(priority=1)
	
	void testLogo() {
		WebElement username = mywait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//input[@placeholder='Username']"))));
		WebElement logo = driver.findElement(By.xpath("//img[@alt='company-branding']"));
		Assert.assertEquals(logo.isDisplayed(), true);
		
	}
	
	@Test(priority=2)
	public void testTitle() {
		String title = driver.getTitle();
		if(title.equals("OrangeHRM")) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
	}
	
	@AfterClass
	void testLogout() {
		
		driver.quit();
	}
	

}
