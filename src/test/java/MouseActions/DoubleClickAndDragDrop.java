package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DoubleClickAndDragDrop {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement field1 =  driver.findElement(By.id("field1"));
        WebElement field2 = driver.findElement(By.id("field1"));
        WebElement button = driver.findElement(By.xpath("//button[@ondblclick='myFunction1()']"));
        WebElement tobedragged = driver.findElement(By.id("draggable"));
        WebElement targetdrag = driver.findElement(By.id("droppable"));
        Actions myact = new Actions(driver);
        field1.clear();
        //field1.sendKeys("Anand");

        myact.doubleClick(button).build().perform();
        myact.dragAndDrop(tobedragged,targetdrag).build().perform();
    }
}
