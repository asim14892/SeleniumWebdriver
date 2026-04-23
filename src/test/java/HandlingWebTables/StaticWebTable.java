package HandlingWebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.List;

public class StaticWebTable {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //Find the number of rows in the table
        int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        System.out.println("Number of rows= "+rows);

        //Find the number of columns
        int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
        System.out.println("Number of columns= "+cols);

        //Read and print all the data from the table

        /*for (int r=2;r<=rows;r++){
            for (int c=1;c<=cols;c++){
                String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();
                //System.out.println("Data in row "+r+" is "+value);
                System.out.print(value+"\t");
            }
            System.out.println();
        }*/

        //Find the bookName with author name as Amit
        //get column number with author name
        int colAuthName = 0;
        List<WebElement> arrHeader = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
        for (int i=0;i<=arrHeader.size();i++){
            String colName = arrHeader.get(i).getText();
            if (colName.equals("Author")){
                colAuthName = i+1;
                System.out.println("The col number is "+colAuthName);
                break;
            }
        }

        //get the books name whose author is Amit
        for (int r=2;r<=rows;r++){
            String AuthName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
            if (AuthName.equals("Amit")){
                //fetch the book name
                String BookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
                System.out.println(BookName);
            }

        }

    }
}
