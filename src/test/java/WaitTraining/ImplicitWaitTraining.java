package WaitTraining;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class ImplicitWaitTraining {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/V4");
        driver.manage().window().maximize();
        //implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement loginPage = driver.findElement(By.xpath("//img[@alt='Guru99 Demo Sites']"));
        if (loginPage.isDisplayed()){
            System.out.println("Login page is displayed");
        }else{
            System.out.println("Login page is not displayed");
        }

        WebElement txtUsername = driver.findElement(By.name("uid"));
        txtUsername.sendKeys("mngr655822");

        WebElement txtPwd = driver.findElement(By.name("password"));
        txtPwd.sendKeys("tagamYB");

        driver.findElement(By.xpath("//input[@value='LOGIN']")).click();

        WebElement homePage = driver.findElement(By.xpath("//marquee[@class='heading3']"));
        if (homePage.isDisplayed()){
            System.out.println("Login successful. Home page is displayed");
        }else {
            System.out .println("Login failed");
        }
    }
}
