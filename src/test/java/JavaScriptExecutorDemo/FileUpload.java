package JavaScriptExecutorDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUpload {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement uploadFiles = driver.findElement(By.xpath("//h2[text()='Upload Files']"));
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView();",uploadFiles);

        WebElement singleUpload = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
        singleUpload.sendKeys("D:\\Selenium\\File Upload\\Test1.txt");


        //WebElement multiUpload = driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
        String file1 = "D:\\Selenium\\File Upload\\Test1.txt";
        String file2 = "D:\\Selenium\\File Upload\\Test2.txt";
        WebElement multiUpload = driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
        multiUpload.sendKeys(file1+"\n"+file2);

    }
}
