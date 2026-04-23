package HandleDropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HandleBootstrapDropdown {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://www.automationtestinginsider.com/2019/12/bootstrap-dropdown-example_12.html");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='bootstrapmenu']"))).click();
        //driver.findElement(By.xpath("//button[@id='bootstrapmenu']")).click();
        List<WebElement> drpdwnValues = driver.findElements(By.xpath("//ul[@class='dropdown-menu']/li"));

        for (WebElement dd:drpdwnValues){
            String value = dd.getText();
            System.out.println(value);
            if (value.equals("HOME")){
                dd.click();
            }
        }

    }
}

