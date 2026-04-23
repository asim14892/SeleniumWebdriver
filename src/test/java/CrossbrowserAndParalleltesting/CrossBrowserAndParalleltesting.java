package CrossbrowserAndParalleltesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserAndParalleltesting {
	
	WebDriver driver;
	WebDriverWait mywait;
	
	
	@BeforeClass
	@Parameters({"browser","url"})
	void launchApp(String browser, String ur) throws InterruptedException {
		
		switch (browser) {
		case "chrome": 
			driver=new ChromeDriver();
			break;
		case "edge": 
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("no browser found");
			return;
		};
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get(ur);
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test
	void testLogo() {
		
		Assert.assertEquals(driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed(), true);
		
	}
	
	@Test
	void testTitle() {
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
		
	}
	
	@AfterClass
	void tesLogout() {
		driver.quit();
		
	}

}
