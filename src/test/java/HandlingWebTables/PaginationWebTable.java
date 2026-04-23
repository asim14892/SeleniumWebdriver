package HandlingWebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PaginationWebTable {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        int rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr")).size();
        //Finding the  number of pages
        int totalPages = driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();

        //reading the data
        for (int i=1;i<=totalPages;i++){
            if (i>1){
                driver.findElement(By.xpath("//ul[@id='pagination']//li["+i+"]")).click();
            }else {

            }
            for (int r=1;r<=rows;r++){
                String productName = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+r+"]/td[2]")).getText();
                String productPrice = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+r+"]/td[3]")).getText();
                driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+r+"]/td[4]//input[@type='checkbox']")).click();
                System.out.println("Product: "+productName+" and the price is :"+productPrice);
            }
            System.out.println();
        }


    }
}
