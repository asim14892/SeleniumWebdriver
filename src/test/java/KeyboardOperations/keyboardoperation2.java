package KeyboardOperations;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class keyboardoperation2 {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        WebElement regLink = driver.findElement(By.xpath("//a[text()='Register']"));
        Actions myact = new Actions(driver);
        myact.keyDown(Keys.CONTROL).click(regLink).keyUp(Keys.CONTROL).build().perform();

        //Set<String> winhandles = driver.getWindowHandles();

        List<String> winHandles = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(winHandles.get(1));

    }
}
