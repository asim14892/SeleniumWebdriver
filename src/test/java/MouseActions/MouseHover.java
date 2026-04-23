package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseHover {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        WebElement menuComp = driver.findElement(By.xpath("//a[text()='Computers']"));
        WebElement menuDesk = driver.findElement(By.xpath("//a[text()='Software']"));

        Actions myact = new Actions(driver);
        myact.moveToElement(menuComp).moveToElement(menuDesk).click().build().perform();
    }
}
