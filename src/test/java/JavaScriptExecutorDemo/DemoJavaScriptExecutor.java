package JavaScriptExecutorDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DemoJavaScriptExecutor {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //use javascript for sendkeys and click. first to use sendkeys
        WebElement name = driver.findElement(By.xpath("//input[@id='name']"));

        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].setAttribute('value','Anand')",name);

        //to click
        WebElement radioBtn = driver.findElement(By.xpath("//input[@id='female']"));
        js.executeScript("arguments[0].click()",radioBtn);

        //Use javascript for scrolling to a point
        js.executeScript("window.scrollBy(0,250)","");
        Thread.sleep(5000);

        //scrolling till end
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        Thread.sleep(5000);

        //scrolling to top
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        Thread.sleep(5000);

        //scrolling till element is visible
        WebElement element = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));
        js.executeScript("arguments[0].scrollIntoView();", element);

        //zoom in and zoom out
        js.executeScript("document.body.style.zoom='50%'");
    }
}
