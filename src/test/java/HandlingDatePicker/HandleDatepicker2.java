package HandlingDatePicker;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleDatepicker2 {

    static void selectFutureDate(WebDriver driver, String expMonth, String expYear, String expDate){
        while (true){
            String currMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currMonth.equals(expMonth) && currYear.equals(expYear)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
        }
        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td//a"));
        for (WebElement dt:allDates){
            if (dt.getText().equals(expDate)){
                dt.click();
                break;
            }

        }
    }

    static void selectPastDate(WebDriver driver, String expMonth, String expYear, String expDate){
        while (true){
            String currMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currMonth.equals(expMonth) && currYear.equals(expYear)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
        }
        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td//a"));
        for (WebElement dt:allDates){
            if (dt.getText().equals(expDate)){
                dt.click();
                break;
            }

        }
    }

    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@id='datepicker']")).click();


        //Date to select
        String expDate = "14";
        //String expMonth = "July";
        //String expYear = "2029";
        //selectFutureDate(driver, "August", "2028", "14");
        selectPastDate(driver, "August", "2023", "14");
    }
}
