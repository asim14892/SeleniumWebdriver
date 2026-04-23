package TakesScreenshotDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class HeadlessTesting {
    public static void main(String args[]) throws InterruptedException {

        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(opt);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        //Thread.sleep(3000);
        //driver.manage().window().maximize();

        String title = driver.getTitle();
        System.out.println(title);
        if (title.equals("Automation Testing Practice")){
            System.out.println("Test passed");
        }else{
            System.out.println("Test failed");
        }
    }
}
