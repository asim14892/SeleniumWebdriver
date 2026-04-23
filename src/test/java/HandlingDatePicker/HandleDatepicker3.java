package HandlingDatePicker;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandleDatepicker3 {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@id='txtDate']")).click();

        String expDate = "14";
        String expMonth = "Jul";
        String expYear = "2030";

        //select date and month

        WebElement currMonth = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));


        Select mondd = new Select(currMonth);
        mondd.selectByVisibleText("Jul");
        Thread.sleep(2000);
        WebElement currYear = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select yrdd = new Select(currYear);
        yrdd.selectByVisibleText(expYear);

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));

        for (WebElement dt:allDates){
            if (dt.getText().equals(expDate)){
                dt.click();
                break;
            }
        }

    }
}
