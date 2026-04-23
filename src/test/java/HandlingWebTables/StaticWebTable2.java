package HandlingWebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.lang.Float.parseFloat;

public class StaticWebTable2 {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://blazedemo.com/");
        driver.manage().window().maximize();

        WebElement departureCity = driver.findElement(By.xpath("//select[@name='fromPort']"));
        Select departCity = new Select(departureCity);
        departCity.selectByVisibleText("Boston");

        WebElement destinationCity = driver.findElement(By.xpath("//select[@name='toPort']"));
        Select destCity = new Select(destinationCity);
        destCity.selectByVisibleText("London");

        driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

        //get the page header
        String pageheader = driver.findElement(By.xpath("//div[@class='container']/h3")).getText();
        System.out.println(pageheader);

        //get number of rows and cols in table
        int rows = driver.findElements(By.xpath("//table[@class='table']/tbody/tr")).size();
        int cols = driver.findElements(By.xpath("//table[@class='table']//th")).size();

        System.out.println("Rows = "+rows+" and columns = "+cols);

        //get the price

        List<String> priceVal = new ArrayList<>();
        List<String> sortedPrice = new ArrayList<>();
        for (int r=1;r<=rows;r++){
            String dollarprice = driver.findElement(By.xpath("//table[@class='table']/tbody/tr["+r+"]//td[6]")).getText();
            String price = dollarprice.replace("$","");
            //System.out.println(parseFloat(price));
            priceVal.add(price);
            Collections.sort(priceVal);
        }
        for (String p:priceVal){
            System.out.println("Array of price: "+p);
        }

        //booking the cheapest flight, get the row number and click on book
        for (int i=1;i<=rows;i++){
            String cheapestPrice = priceVal.get(0);
            String actualprice = driver.findElement(By.xpath("//table[@class='table']/tbody/tr["+i+"]//td[6]")).getText();
            if (actualprice.contains(cheapestPrice)){
                driver.findElement(By.xpath("//table[@class='table']/tbody/tr["+i+"]//td[1]")).click();
                break;
            }

        }

        String reserveFlightheader = driver.findElement(By.xpath("//div[@class='container']/h2")).getText();
        System.out.println(reserveFlightheader);

        //filling the details
        driver.findElement(By.id("inputName")).sendKeys("Asim Anand");
        driver.findElement(By.id("address")).sendKeys("Patel Nagar Bhurkunda");
        driver.findElement(By.cssSelector("#city")).sendKeys("Ramgarh");
        driver.findElement(By.cssSelector("#state")).sendKeys("Jharkhand");
        driver.findElement(By.id("zipCode")).sendKeys("829111");
        driver.findElement(By.id("creditCardNumber")).sendKeys("123412341234");
        driver.findElement(By.id("creditCardMonth")).sendKeys("12");
        driver.findElement(By.name("creditCardYear")).sendKeys("2035");
        driver.findElement(By.name("nameOnCard")).sendKeys("Asim Anand");

        driver.findElement(By.id("rememberMe")).click();
        driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();

    }
}
