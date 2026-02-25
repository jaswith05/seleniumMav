package seleniumTest;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import com.opencsv.CSVReader;

public class CsvTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        
      
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @DataProvider(name = "CsvData")
    public Object[][] getCsvData() throws Exception {
        
        InputStream is = getClass().getClassLoader().getResourceAsStream("TestData - Sheet1.csv");
        
        if (is == null) {
            throw new RuntimeException("Could not find TestData.csv in src/test/resources!");
        }

       
        CSVReader reader = new CSVReader(new InputStreamReader(is));
        
 
        List<String[]> allData = reader.readAll();
        reader.close();

       
        Object[][] data = new Object[allData.size() - 1][];

        for (int i = 1; i < allData.size(); i++) {
            data[i - 1] = allData.get(i);
        }

        return data;
    }

    @Test(dataProvider = "CsvData")
    public void loginTest(String Username, String Password, String ExpectedResult) {
     
        driver.findElement(By.id("user-name")).sendKeys(Username);
        driver.findElement(By.id("password")).sendKeys(Password);
        driver.findElement(By.id("login-button")).click();

     
        if (ExpectedResult.trim().equalsIgnoreCase("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Login failed for success scenario");
        } else {
            
            Assert.assertTrue(driver.getPageSource().contains("Epic sadface"), "Error message not found for fail scenario");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
