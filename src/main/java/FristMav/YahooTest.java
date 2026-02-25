package FristMav;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class YahooTest {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		try {
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(20));
		
		driver.get("https://in.mail.yahoo.com");
		
		WebElement signin=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signin-main\"]/div[1]/a")));
		signin.click();
		
		WebElement username=wait.until(ExpectedConditions.elementToBeClickable(By.name("username")));
		username.sendKeys("jashwithjanjirala@gmail.com"+Keys.ENTER);
		

		
		WebElement password=wait.until(ExpectedConditions.elementToBeClickable(By.name("password")));
		password.sendKeys("Vukj@1234"+Keys.ENTER);

	
		}
		
		catch(Exception e) {
			System.out.println("Message: "+e.getMessage());
		}
		finally {
				//driver.quit();
			}
	}

}
