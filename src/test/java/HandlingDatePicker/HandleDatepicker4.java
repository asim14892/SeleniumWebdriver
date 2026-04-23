package HandlingDatePicker;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandleDatepicker4 {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        String expDate = "14";
        String expMonth = "Jul";
        String expYear = "2030";

        //driver.findElement(By.xpath("//div[@pseudo='-internal-datetime-container']")).click();
        WebElement shadowhost = driver.findElement(By.cssSelector("shadow-host-css-selector"));
        SearchContext shadowroot = shadowhost.getShadowRoot();
        WebElement divElement = shadowroot.findElement(By.cssSelector("div.your-div-class"));
        divElement.click();
    }

}
