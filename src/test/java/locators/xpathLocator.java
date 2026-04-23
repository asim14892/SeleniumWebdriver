package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathLocator {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        //Check home page is visible
        boolean homePage = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
        if(homePage==true){
            System.out.println("Home page is displayed");
        } else{
            System.out.println("Home page not displayed");
        }

        //driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Mobiles");
        //driver.findElement(By.xpath("//button[@type='submit']")).click();

       /* driver.findElement(By.xpath("//a[text()='Register']")).click();

        boolean registerPage = driver.findElement(By.xpath("//h2[text()='Your Personal Details']")).isDisplayed();
        if(registerPage==true){
            System.out.println("Register your details page is displayed");
        }else{
            System.out.println("Register your details page is NOT displayed");
        }*/
        //driver.findElement(By.xpath("//a[text()='Computers']")).click();
        driver.findElement(By.xpath("//a[starts-with()='Computers']")).click();

    }
}
