import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.DataProvider;
public class ExcelDataProvider {
    @DataProvider(name = "loginData")
    public Object[][] getData() throws Exception {
        FileInputStream fis = new FileInputStream("testdata/LoginData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");
        int rowCount = sheet.getLastRowNum();
        Object[][] data = new Object[rowCount][2];
        for (int i = 1; i <= rowCount; i++) {
            data[i - 1][0] = sheet.getRow(i)
                    .getCell(0).getStringCellValue();
            data[i - 1][1] = sheet.getRow(i)
                    .getCell(1).getStringCellValue();
        }
        workbook.close();
        fis.close();
        return data;
    }
}