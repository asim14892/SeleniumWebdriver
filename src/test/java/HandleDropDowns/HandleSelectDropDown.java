package HandleDropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

public class HandleSelectDropDown {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement ctryDrpdown = driver.findElement(By.xpath("//select[@id='country']"));
        Select drpdown = new Select(ctryDrpdown);

        drpdown.selectByVisibleText("India");
        Thread.sleep(1000);
        drpdown.selectByValue("china");
        Thread.sleep(1000);
        drpdown.selectByIndex(2);

        List<WebElement> dd = drpdown.getOptions();
        for (WebElement ddown:dd){
            System.out.println(ddown.getText());
        }
        driver.quit();
    }
}
