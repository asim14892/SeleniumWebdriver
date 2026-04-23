package ExcelFileshandling;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WriteDynamicData2 {
    public static void main(String args[]) throws IOException {
        FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\DynamicData2.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet("DynamicData2");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int lastRow = sc.nextInt();
        System.out.println("Enter number of columns");
        int lastCol = sc.nextInt();

        for (int r=0;r<=lastRow;r++){
            XSSFRow currRow = sheet.createRow(r);
            for (int c=0;c<lastCol;c++){
                XSSFCell currCell = currRow.createCell(c);
                currCell.setCellValue(sc.next());

            }
        }
        wb.write(file);
        wb.close();
        file.close();
        System.out.println("File Created");

    }
}
