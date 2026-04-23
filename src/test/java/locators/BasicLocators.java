package locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicLocators {
    public static void main(String args[]) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();
        //String homePageTitle = driver.findElement(By.)

        //Assert.assertEquals(, null);

        driver.findElement(By.linkText("Register")).click();

        driver.findElement(By.id("customer.firstName")).sendKeys("Asim");
        driver.findElement(By.id("customer.lastName")).sendKeys("Anand");
        driver.findElement(By.id("customer.address.street")).sendKeys("Morabadi");
        driver.findElement(By.id("customer.address.city")).sendKeys("Ranchi");
        driver.findElement(By.id("customer.address.state")).sendKeys("Jharkhand");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("829100");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("7205745377");
        driver.findElement(By.id("customer.ssn")).sendKeys("1419");
        driver.findElement(By.id("customer.username")).sendKeys("asim1419");
        driver.findElement(By.id("customer.password")).sendKeys("Molu@14892");
        driver.findElement(By.id("repeatedPassword")).sendKeys("Molu@14892");
        driver.findElement(By.cssSelector("input.button")).click();

    }
}