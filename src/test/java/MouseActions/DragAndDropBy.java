package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragAndDropBy {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //find the min slider
        Actions myact = new Actions(driver);
        WebElement minSlider = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
        System.out.println(minSlider.getLocation());
        myact.dragAndDropBy(minSlider, 50, 0).build().perform();
        WebElement maxSlider = driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
        System.out.println(maxSlider.getLocation());
        myact.dragAndDropBy(maxSlider, 50, 0).build().perform();
         
    }
}
