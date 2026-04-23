package launchBrowser;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class launchBrowser {public static void main(String args[]){
        ChromeDriver driver = new ChromeDriver();
        //driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.navigate().to("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().timeouts().implicitlyWait((Duration.ofSeconds(10)));
        driver.manage().window().maximize();

        String actualTitle = driver.getTitle();

        if(actualTitle.equals("ParaBank | Welcome | Online Banking")){
            System.out.println("The title of the page is correct: "+actualTitle);
        }else{
            System.out.println("The title is inccorect: "+actualTitle);
        }



}
}




