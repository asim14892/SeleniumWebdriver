package NavigationAndhandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Windowhandles {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(5));

        //driver.navigate().to("https://testautomationpractice.blogspot.com/");
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement heading = driver.findElement(By.xpath("//div[@class='titlewrapper']/h1"));
        String header = heading.getText();
        if (header.equals("Automation Testing Practice")){
            System.out.println("true");
        }
        driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Selenium");
        driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
        WebElement srchResults = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Wikipedia1_wikipedia-search-results-header")));
        //Thread.sleep(5000);
        //count the number of links
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("The total number of links: "+allLinks.size());

        for (WebElement link:allLinks){
            String linkName=link.getText();
            System.out.println(linkName);
           if (linkName.equals("Selenium")||linkName.equals("Selenium in biology")||linkName.equals("Selenium (software)")||linkName.equals("Selenium disulfide")||linkName.equals("Selenium dioxide")||linkName.equals("More »")){
               link.click();
           }
        }

        Set<String> winIds = driver.getWindowHandles();
        for (String wid:winIds){
            String title = driver.switchTo().window(wid).getTitle();
            System.out.println(title);
            if (title.equals("Selenium dioxide - Wikipedia")||title.equals("Selenium disulfide - Wikipedia")){
                driver.close();
            }

        }
    }
}
