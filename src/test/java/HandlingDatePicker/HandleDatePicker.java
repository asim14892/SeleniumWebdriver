package HandlingDatePicker;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandleDatePicker {
    public static void main(String args[]) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://dummy-tickets.com/buyticket");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[@data-tab='#twotabtabtthree']")).click();
        Thread.sleep(5000);
        WebElement fromCity = driver.findElement(By.xpath("//form[@id='both_oneway']//input[@name='source[]']"));
        WebElement destCity = driver.findElement(By.xpath("//form[@id='both_oneway']//input[@name='destination[]']"));

        String fromCityCode = "DEL";
        String destCityCode = "BSB";
        fromCity.sendKeys("new delhi");
        Thread.sleep(5000);

        List<WebElement> fromDropdown = driver.findElements(By.xpath("//ul[@class='suggestions-list']//div[@class='code']"));

        for (WebElement dd:fromDropdown){
            String dropDownText = dd.getText();
            System.out.println(dropDownText);
            dd.click();
            break;
        }
        Thread.sleep(2000);
        /*destCity.sendKeys("melbourne");
        List<WebElement> destDropdown = driver.findElements(By.xpath("//ul[@class='suggestions-list']//div[@class='code']"));
        Thread.sleep(2000);
        for (WebElement dd1:destDropdown){
            String dropDownText1 = dd1.getText();
            System.out.println(dropDownText1);
            dd1.click();
            break;
        }
*/
        driver.findElement(By.xpath("//form[@id='both_oneway']//input[@name='departure[]']")).click();
        WebElement yearDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        WebElement monthDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));

        Select yeardd = new Select(yearDropdown);
        Select monthdd = new Select(monthDropdown);

        yeardd.selectByVisibleText("2025");
        Thread.sleep(1000);
        //monthdd.selectByVisibleText("Aug");
        monthdd.selectByValue("8");




    }
}
