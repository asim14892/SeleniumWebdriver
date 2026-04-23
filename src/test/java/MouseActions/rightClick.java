package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class rightClick {
    public static void main(String args[]){

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.softwaretestingmentor.com/automation-practice-page-right-click-demo/");
        driver.manage().window().maximize();

        WebElement rightClick =  driver.findElement(By.xpath("//h2[text()='Right Click Demo']"));
        Actions myact = new Actions(driver);
        myact.contextClick(rightClick).build().perform();

        driver.findElement(By.linkText("Connect with me")).click();
    }
}
