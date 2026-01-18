package dataReader;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;

public class ExcelDataReader {

    @Test
    public void excelConnectionRead() throws IOException {
// connect with the external File in read only mode
FileInputStream fis = new FileInputStream("C:\\Users\\islam\\IdeaProjects\\Batch-10-cucumber-project\\src\\test\\java\\externalFolder\\TestData_1.xlsx");
    // Open the excel file
        XSSFWorkbook workbook = new XSSFWorkbook(fis);// workbook open
        // connect with Sheet
        XSSFSheet sheet = workbook.getSheet("Data1");

        int rowNumber = sheet.getPhysicalNumberOfRows();
        System.out.println(rowNumber);

        int columnCount =  sheet.getRow(3).getPhysicalNumberOfCells();
        System.out.println(columnCount);

        String DontKnow = sheet.getRow(3).getCell(1).getStringCellValue();
        System.out.println(DontKnow);


    }
}
