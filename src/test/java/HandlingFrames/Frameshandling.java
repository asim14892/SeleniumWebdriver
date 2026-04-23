package HandlingFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Frameshandling {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.hyrtutorials.com/p/frames-practice.html");
        driver.manage().window().maximize();

        driver.switchTo().frame("frm1");
        WebElement headerImg = driver.findElement(By.id("Header1_headerimg"));
        if (headerImg.isDisplayed()){
            System.out.println("Image is displayed");
        }
        driver.switchTo().defaultContent();
    }
}
