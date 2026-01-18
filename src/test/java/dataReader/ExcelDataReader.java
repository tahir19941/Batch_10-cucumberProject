package dataReader;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
@Test
public class ExcelDataReader {

public void excelConnectionRead() throws IOException {
    // connect with the file and read any data from excel file

    FileInputStream fis= new FileInputStream("C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\java\\externalFolder\\testData2.xlsx");

    // open the excel file
    XSSFWorkbook workbook = new XSSFWorkbook(fis);
    // connect with the sheet
    XSSFSheet sheet = workbook.getSheet("Sheet1");

    int rowNumber = sheet.getPhysicalNumberOfRows();
    System.out.println(rowNumber);

    int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
    System.out.println(columnCount);

    String DontKnow = sheet.getRow(1).getCell(0).getStringCellValue();
    System.out.println(DontKnow);
}


public void excelConnectionWrite() throws FileNotFoundException {
    // write any data in excel file

    FileOutputStream fos=new FileOutputStream("C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\resources\\testData1.xlsx");

}

}
