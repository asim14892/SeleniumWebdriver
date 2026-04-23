package NavigationAndhandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class NavigationCommands {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/V4");
        driver.manage().window().maximize();

        driver.findElement(By.name("uid")).sendKeys("mngr655822");
        driver.findElement(By.name("password")).sendKeys("tagamYB");
        driver.findElement(By.xpath("//input[@value='LOGIN']")).click();

        driver.findElement(By.xpath("//a[text()='New Customer']")).click();
        driver.findElement(By.xpath("//a[text()='Edit Customer']")).click();

        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());
    }
}
