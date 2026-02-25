package seleniumTest;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTestData {

    @DataProvider(name = "excelData")
    public Object[][] testDataFeed() throws Exception {
        String path = "src/test/resources/TestData.xlsx";
        return WorkBook.getEcelData(path, "Sheet1");
    }

    @Test(dataProvider = "excelData")
    public void loginTest(String username, String password, String status) {
        // 1. Initialize Driver
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // 3. Validation (Simple console print for this example)
        System.out.println("Testing login for: " + username + " | Expected: " + status);

        driver.quit();
    }
}