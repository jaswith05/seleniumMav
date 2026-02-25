package FristMav;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Keys;

public class LoginPage {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		
		try {
			driver.manage().window().maximize();
			driver.get("https://the-internet.herokuapp.com/login");
			
			WebElement username=wait.until(ExpectedConditions.elementToBeClickable(By.id("username")));
			username.sendKeys("tomsmith");
			
			WebElement password =wait.until(ExpectedConditions.elementToBeClickable(By.id("password")));
			password.sendKeys("SuperSecretPassword!"+Keys.ENTER);
			Thread.sleep(2000);
			
			
			WebElement logout=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"content\"]/div/a/i")));
			logout.click();
			
		}catch(Exception e) {
			
			System.out.println("Message: "+e.getMessage());
		}

	}

}
