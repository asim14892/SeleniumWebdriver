package HandleCheckBoxAndAlerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleCheckbox {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        //Select a particular checkbox
        /*WebElement chkBox = driver.findElement(By.xpath("//input[@id='sunday']"));
        chkBox.click();
        */
        //Select multiple checkboxes
        List<WebElement> dayChkBoxes = driver.findElements(By.xpath("//input[@class='form-check-input'][@type='checkbox']"));
        /*for (WebElement cbox:dayChkBoxes){
            cbox.click();
        }*/
        //Select few check boxes(1,2,3)
        /*for (int i=0;i<dayChkBoxes.size();i++){
            dayChkBoxes.get(i).click();
            if (dayChkBoxes.get(i).isSelected()){
                dayChkBoxes.get(i).click();
            }else{

            }
        }*/


        //checkboxes in table
        List<WebElement> tblCheckboxes = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[4]"));
        for (int i=0;i< tblCheckboxes.size();i++){
            tblCheckboxes.get(i).click();
        }
    }

}
