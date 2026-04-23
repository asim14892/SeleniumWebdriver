package ShadowDom;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ShadowDom {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://letcode.in/shadow");
        driver.manage().window().maximize();

        //This Element is inside single shadow DOM.
        String cssSelectorForHost1 = "#open-shadow";
        Thread.sleep(1000);
        SearchContext shadowroot = driver.findElement(By.cssSelector("#open-shadow")).getShadowRoot();
        Thread.sleep(1000);
        shadowroot.findElement(By.cssSelector("#fname")).sendKeys("Asim");

        //String ccSelectorForHost2 = ".control";
        SearchContext shadowroot2 = driver.findElement(By.cssSelector(".field")).getShadowRoot();
        Thread.sleep(1000);
        shadowroot2.findElement(By.cssSelector("#lname")).sendKeys("Anand");
    }
}
