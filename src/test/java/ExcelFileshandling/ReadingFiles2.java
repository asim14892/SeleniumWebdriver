package ExcelFileshandling;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingFiles2 {
    public static void main(String args[]) throws IOException {
        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\DataReading.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook(file);
        XSSFSheet sheet = wb.getSheet("Sheet1");

        int lastRow = sheet.getLastRowNum();
        int lastCol = sheet.getRow(0).getLastCellNum();

        for (int r=0;r<=lastRow;r++){
            XSSFRow currRow = sheet.getRow(r);
            for (int c=0;c<lastCol;c++){
                XSSFCell currCell = currRow.getCell(c);
                String value = currCell.toString();
                System.out.print(value+"\t");
            }
            System.out.println();
        }

    }
}
