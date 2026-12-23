import org.testng.annotations.Test;
public class ExcelDataTest {
    @Test(
            dataProvider = "loginData",
            dataProviderClass = ExcelDataProvider.class
    )
    public void loginTest(String username, String password) {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("-------------------");
    }
}