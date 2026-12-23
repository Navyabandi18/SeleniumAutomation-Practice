import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static void main(String[] args) throws Exception {

        FileInputStream fis =
                new FileInputStream("testdata/LoginData.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int rowCount = sheet.getLastRowNum();

        for (int i = 1; i <= rowCount; i++) {

            String username = sheet.getRow(i)
                    .getCell(0).getStringCellValue();

            String password = sheet.getRow(i)
                    .getCell(1).getStringCellValue();

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
        }

        workbook.close();
        fis.close();
    }
}
