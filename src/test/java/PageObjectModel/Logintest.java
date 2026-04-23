package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Logintest {
	WebDriver driver;
	//LoginPageWPF lp;
	LoginPagePF lp;
	
	
	@BeforeClass
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	
	
	@Test
	public void testLogin() {
		//lp = new LoginPageWPF(driver);
		lp = new LoginPagePF(driver);
		
		lp.setUsername("Admin");
		lp.setPassword("admin123");
		lp.clickLogin();
	}
	
	
	@AfterClass
	public void tearDown() throws InterruptedException {
		//Thread.sleep(5000);
		driver.quit();
	}
	
}
