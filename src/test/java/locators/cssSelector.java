package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        driver.manage().window().maximize();

        //Enter username and pwd using cssSelector
        driver.findElement(By.cssSelector("input[name='username']")).sendKeys("asim14892");
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("Molu@14892");

        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        WebElement welcomeElement = driver.findElement(By.cssSelector("p[class='smallText'] b"));
        String welcomeText = welcomeElement.getText();
        System.out.println(welcomeText);

    }
}
