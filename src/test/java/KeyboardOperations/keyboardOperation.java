package KeyboardOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardOperation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://compare-text.com/");
        driver.manage().window().maximize();
        
        WebElement field1 = driver.findElement(By.xpath("//textarea[@id='original-text']"));
        field1.clear();
        field1.sendKeys("Hello World");
        Thread.sleep(5000);
        Actions myact = new Actions(driver);
        
        //press ctrl+a, then ctrl+c, then tab then ctrl+v
        
        myact.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).build().perform();
        myact.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
        //myact.keyDown(Keys.TAB).build().perform();
        driver.findElement(By.xpath("//textarea[@id='modified-text']")).clear();
        driver.findElement(By.xpath("//textarea[@id='modified-text']")).click();
        myact.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
        System.out.println("Finished");
        
        
        
        

	}

}
