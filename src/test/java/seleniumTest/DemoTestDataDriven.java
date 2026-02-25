package seleniumTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.AfterMethod;
import org.testng.Assert;


public class DemoTestDataDriven {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeMethod
	public void setup() {
		driver=new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();	
		String title=driver.getTitle();
		Assert.assertEquals(title, "Swag Labs");
	}
	@DataProvider(name="LoginDetails")
	public Object[][] getValues(){
		return new Object[][] {
			{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},{"problem_user","secret_sauce"}
		};
		}
	
	@Test(dataProvider="LoginDetails")
		public void login(String un, String ps) {
		driver.findElement(By.id("user-name")).sendKeys(un);
		driver.findElement(By.id("password")).sendKeys(ps);
		driver.findElement(By.id("login-button")).click();
	}
	
	
	
	}
