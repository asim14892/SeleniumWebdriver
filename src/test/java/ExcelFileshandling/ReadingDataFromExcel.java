package ExcelFileshandling;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadingDataFromExcel {
    public static void main(String args[]) throws IOException {
        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\Data.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(file);
        XSSFSheet sheet = wb.getSheet("Sheet1");

        int lastRow = sheet.getLastRowNum();
        int lastCol = sheet.getRow(0).getLastCellNum();
        System.out.println("Number of rows: "+lastRow+" and number of cols: "+lastCol);

        for (int r=0;r<=lastRow;r++){
            XSSFRow currentRow = sheet.getRow(r);
            for (int c=0;c<lastCol;c++){
                //get column
                XSSFCell currentCol = currentRow.getCell(c);
                System.out.print(currentCol.toString()+"\t");
            }
            System.out.println();
        }

        wb.close();
        file.close();
    }
}
