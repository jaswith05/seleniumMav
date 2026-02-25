package FristMav;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HackerRankTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new EdgeDriver();
		try {
		
		driver.manage().window().maximize();	
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://www.hackerrank.com/");
		
		WebElement login=wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log In")));
		login.click();
		
		WebElement DevLogin=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/section[1]/div[1]/div/div/div[3]/a")));
		DevLogin.click();
		
		WebElement username=wait.until(ExpectedConditions.elementToBeClickable(By.name("username")));
		username.sendKeys("jaswithjanjirala@gmail.com");
		
		WebElement password=wait.until(ExpectedConditions.elementToBeClickable(By.name("password")));
		password.sendKeys("Vukj@1234"+Keys.ENTER);
		
		
		WebElement profileImg=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"radix-:R398m:\"]/div/div/div/span/img")));
		profileImg.click();
		
		
		WebElement profile=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#radix-\\:R398mH1\\: > div:nth-child(1)")));
		profile.click();
		
		Thread.sleep(5000);
		System.out.println(driver.getCurrentUrl());
		
		
		//Thread.sleep(2000);
		
		}
		
		catch(Exception e) {
			System.out.println("Message: "+e.getMessage());
		}
		finally {
				//driver.quit();
			}
		}
		
	}

