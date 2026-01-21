package demo.selenium;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ReadExcelDemo {

    public static void main(String[] args) throws Exception {

        FileInputStream fis = new FileInputStream("C:\\Users\\sneha\\Downloads\\sample_testdata.xlsx");

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("Sheet1");

        String username = sheet.getRow(1).getCell(0).getStringCellValue();
        String password = sheet.getRow(1).getCell(1).getStringCellValue();

        System.out.println(username);
        System.out.println(password);

        wb.close();
    }
}
