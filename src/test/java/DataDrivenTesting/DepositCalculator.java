package DataDrivenTesting;

import ExcelUtils.ExcelUtilities;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class DepositCalculator {
    public static void main(String args[]) throws IOException, InterruptedException {
        //making the application ready
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor)driver;


        //reading the data and passing to application
        String filePath = System.getProperty("user.dir")+"\\TestData\\abc.xlsx";
        int numOfRows = ExcelUtilities.getRowNum(filePath,"Sheet1");

        for (int i=1;i<=numOfRows;i++){
            String depAmt = ExcelUtilities.getCellData(filePath,"Sheet1",i,0);
            String lenOfCD = ExcelUtilities.getCellData(filePath,"Sheet1",i,1);
            String apy = ExcelUtilities.getCellData(filePath,"Sheet1",i,2);
            //String compounding = ExcelUtilities.getCellData(filePath,"Sheet1",i,3);
            String expMaturity = ExcelUtilities.getCellData(filePath,"Sheet1",i,3);
            String expResult = ExcelUtilities.getCellData(filePath,"Sheet1",i,4);

            //Thread.sleep(5000);

            WebElement deposit = driver.findElement(By.xpath("//input[@formcontrolname='cdAmount']"));
            deposit.clear();
            deposit.sendKeys(depAmt);
            //Thread.sleep(2000);

            WebElement tenure = driver.findElement(By.xpath("//input[@formcontrolname='cdLength']"));
            tenure.clear();
            tenure.sendKeys(lenOfCD);
            //Thread.sleep(2000);

            WebElement roi = driver.findElement(By.xpath("//input[@formcontrolname='cdRate']"));
            roi.clear();

            js.executeScript("arguments[0].value = arguments[1];",roi,apy);
            Actions myact = new Actions(driver);
            myact.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
            Thread.sleep(1000);


             WebElement componding = driver.findElement(By.xpath("//div[@id='mat-select-value-0']"));
             componding.click();

             driver.findElement(By.xpath("//mat-option[@id='mat-option-4']")).click();

             driver.findElement(By.xpath("//button[@id='CIT-chart-submit']")).click();
            Thread.sleep(2000);
             //validation


            WebElement actualmaturityAmt = driver.findElement(By.xpath("//span[@id='displayTotalValue']"));
            String actualMaturity = actualmaturityAmt.getText();
            js.executeScript("arguments[0].scrollIntoView();",actualmaturityAmt);
            String actualmaturitywithoutdollar = actualMaturity.replaceAll("[^0-9.]","");



            if (Double.parseDouble(actualmaturitywithoutdollar)==Double.parseDouble(expMaturity)){
                System.out.println("Test passed");
                ExcelUtilities.setCellData(filePath,"Sheet1",i,5,"Passed");

            }else{
                System.out.println("Test failed");
                ExcelUtilities.setCellData(filePath,"Sheet1",i,5,"Failed");
            }

        }

    }
}
