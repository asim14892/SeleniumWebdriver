package TestNG_Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class OrangeHRMTestCase {

    WebDriver driver;
    WebDriverWait mywait;
    @Test(priority = 1)
    public void launchApp(){
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    //verify logo
    @Test(priority = 2)
    public void verifyLogo(){
        WebElement img = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='company-branding']")));
        boolean imageStatus = img.isDisplayed();
        if (imageStatus==true){
            System.out.println("image displayed");
        }else{
            System.out.println("Image NOT displayed");
        }
    }

    //login
    @Test(priority = 3)
    public void loginApp(){

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }

    @Test(priority = 4)
    public void logoutApp(){
        driver.quit();
    }

}
