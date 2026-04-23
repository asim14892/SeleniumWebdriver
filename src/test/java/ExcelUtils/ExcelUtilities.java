package ExcelUtils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtilities {

    public static FileInputStream fi;
    public static FileOutputStream fo;
    public static XSSFWorkbook wb;
    public static XSSFSheet sheet;
    public static XSSFRow rowNum;
    public static XSSFCell cellNum;

    //get row number
    public static int getRowNum(String xlfile,String xlsheet) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sheet = wb.getSheet(xlsheet);
        int rowCount = sheet.getLastRowNum();
        wb.close();
        fi.close();
        return rowCount;
    }

    //get col number
    public static int getColNumber(String xlfile, String xlsheet, int rowval) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sheet = wb.getSheet(xlsheet);
        XSSFRow rowNumber = sheet.getRow(rowval);
        int colNumber = rowNumber.getLastCellNum();
        wb.close();
        fi.close();
        return colNumber;
    }

    //get cell data
    public static String getCellData(String xlfile, String xlsheet, int rowval, int colval) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sheet = wb.getSheet(xlsheet);
        rowNum = sheet.getRow(rowval);
        cellNum = rowNum.getCell(colval);
        String data;
        try{
            DataFormatter formatter = new DataFormatter();
            data = formatter.formatCellValue(cellNum);
        }catch (Exception e){
            data="";
        }
        wb.close();
        fi.close();
        return data;


    }

    public static void setCellData(String xlfile, String xlsheet, int rownumber, int colnumber, String data) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sheet = wb.getSheet(xlsheet);
        rowNum= sheet.getRow(rownumber);
        cellNum = rowNum.createCell(colnumber);
        cellNum.setCellValue(data);
        fo = new FileOutputStream(xlfile);
        wb.write(fo);
        wb.close();
        fi.close();
        fo.close();

    }
}
