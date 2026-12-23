import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class FirstTestNG{
    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {
                {"Navya", "123"},
                {"Rahul", "456"},
                {"Priya", "789"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        System.out.println(username);
    }
}