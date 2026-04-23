package TakesScreenshotDemo;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class CaptureScreenshot {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        //Capture full screenshot -> it uses TakesScreenshot interface

        TakesScreenshot ts = (TakesScreenshot)driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        File tgtFile = new File(System.getProperty("user.dir")+"\\Screenshots\\ss1.png");
        sourceFile.renameTo(tgtFile);

        //capture specific area of screen -> it takes webelement interface
        WebElement featuredProd = driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
        File sourceFile1 = featuredProd.getScreenshotAs(OutputType.FILE);
        File tgtFile1 = new File(System.getProperty("user.dir")+"\\Screenshots\\featured_products.png");
        sourceFile1.renameTo(tgtFile1);

        //capture a particular webelement
        WebElement feedback = driver.findElement(By.xpath("//strong[text()='Do you like nopCommerce?']"));
        File sourceFile3 = feedback.getScreenshotAs(OutputType.FILE);
        File tgtFile3 = new File(System.getProperty("user.dir")+"\\Screenshots\\feedback.png");
        sourceFile3.renameTo(tgtFile3);

        //


    }
}
