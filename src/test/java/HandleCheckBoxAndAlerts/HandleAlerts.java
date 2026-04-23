package HandleCheckBoxAndAlerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandleAlerts {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();

        mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='text-center']")));
        driver.findElement(By.xpath("//button[@id='alertButton']")).click();
        //Thread.sleep(3000);
        Alert myalert = driver.switchTo().alert();
        System.out.println(myalert.getText());
        Thread.sleep(3000);
        myalert.accept();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[@id='confirmButton']")).click();
        Alert myalert1 = driver.switchTo().alert();
        Thread.sleep(3000);
        myalert1.accept();
        //myalert1.dismiss(); promtButton
        driver.findElement(By.xpath("//button[@id='promtButton']")).click();
        Thread.sleep(3000);
        Alert myalert2 = driver.switchTo().alert();
        myalert2.sendKeys("Welcome");
        myalert2.accept();
        Thread.sleep(3000);
        //explicit wait
        driver.findElement(By.xpath("//button[@id='alertButton']")).click();
        Alert myalert3 = (Alert) mywait.until(ExpectedConditions.alertIsPresent());
        myalert3.accept();


    }
}
