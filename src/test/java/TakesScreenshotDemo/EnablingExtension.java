package TakesScreenshotDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class EnablingExtension {
    public static void main(String args[]){
        ChromeOptions opt = new ChromeOptions();
        File fs = new File("C:\\Users\\asima\\IdeaProjects\\CRX_Files\\SelectorsHub-Chrome-Web-Store.crx");
        opt.addExtensions(fs);

        WebDriver driver = new ChromeDriver(opt);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
    }
}
