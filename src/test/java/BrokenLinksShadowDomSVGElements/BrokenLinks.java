package BrokenLinksShadowDomSVGElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinks {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        driver.manage().window().maximize();

        int NumOfBrokenLinks = 0;
        //get the broken links
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total number of Links: "+allLinks.size());

        try{
            for (WebElement linkElement:allLinks){
                String hrefValue = linkElement.getAttribute("href");
                if (hrefValue==null||hrefValue.isEmpty()){
                    continue;
                }

                URL linkUrl = new URL(hrefValue);
                HttpURLConnection conn = (HttpURLConnection)linkUrl.openConnection();
                int resCode = conn.getResponseCode();

                if (resCode>=400){
                    System.out.println(hrefValue+"---->The link is broken");
                    NumOfBrokenLinks = NumOfBrokenLinks+1;
                }else{
                    System.out.println(hrefValue+"---->The link is not broken");
                }


            }
        }catch (Exception e){

        }
        System.out.println("Number of broken links: "+NumOfBrokenLinks);
    }
}
