package ExcelFileshandling;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingDataToExcel {
    public static void main(String args[]) throws IOException {
        FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\WriteData.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet("WrittenData");

        XSSFRow row1 = sheet.createRow(0);
            row1.createCell(0).setCellValue("Car Company");
            row1.createCell(1).setCellValue("Car Name");
            row1.createCell(2).setCellValue("Price");
            row1.createCell(3).setCellValue("Year of manufacturing");

        XSSFRow row2 = sheet.createRow(1);
            row2.createCell(0).setCellValue("Honda");
            row2.createCell(1).setCellValue("City");
            row2.createCell(2).setCellValue("1500000");
            row2.createCell(3).setCellValue("2026");

        XSSFRow row3 = sheet.createRow(2);
            row3.createCell(0).setCellValue("Kia");
            row3.createCell(1).setCellValue("Carens");
            row3.createCell(2).setCellValue("1400000");
            row3.createCell(3).setCellValue("2026");

            wb.write(file);
            wb.close();
            file.close();
        System.out.println("File created");

    }
}
