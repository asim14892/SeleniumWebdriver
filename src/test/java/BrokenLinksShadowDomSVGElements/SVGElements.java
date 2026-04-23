package BrokenLinksShadowDomSVGElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SVGElements {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[contains(@class,'orangehrm-login-button')]")).click();


        //a[@class='oxd-main-menu-item']//*[name='svg']


        driver.findElement(By.xpath("//*[name()='svg' and @class='oxd-icon orangehrm-upgrade-icon']")).click();

    }
}
