package FristMav;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.Keys;

import org.openqa.selenium.interactions.Actions;


public class SecondMavenExample {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		
		try {
			driver.manage().window().maximize();
			driver.get("https://www.saucedemo.com/");
			
			WebElement username=driver.findElement(By.name("user-name"));
			username.sendKeys("standard_user");
			
			WebElement password=driver.findElement(By.name("password"));
			password.sendKeys("secret_sauce");
			Thread.sleep(2000);
			
			WebElement login=driver.findElement(By.name("login-button"));
			login.click();
			Thread.sleep(2000);
			
			WebElement addtocart=driver.findElement(By.name("add-to-cart-sauce-labs-backpack"));
			addtocart.click();
			Thread.sleep(2000);
			
			WebElement addtocart1=driver.findElement(By.name("add-to-cart-sauce-labs-bike-light"));
			addtocart1.click();
			Thread.sleep(2000);
			
			WebElement cartitems=driver.findElement(By.className("shopping_cart_link"));
			cartitems.click();
			Thread.sleep(2000);
			
			WebElement checkout=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
			checkout.click();
			Thread.sleep(2000);
			
			WebElement Details_name=driver.findElement(By.id("first-name"));
			Details_name.sendKeys("jaswith");
			Thread.sleep(2000);
			
			WebElement Details_paswd=driver.findElement(By.id("last-name"));
			Details_paswd.sendKeys("Janjirala");
			Thread.sleep(2000);
			
			WebElement Details_ZipCode= driver.findElement(By.name("postalCode"));
			Details_ZipCode.sendKeys("1234");
			Thread.sleep(2000);
			
			WebElement Continue=driver.findElement(By.name("continue"));
			Continue.click();
			Thread.sleep(2000);
			
			WebElement finish=driver.findElement(By.id("finish"));
			finish.click();
			Thread.sleep(2000);
			
			WebElement BackHome=driver.findElement(By.id("back-to-products"));
			BackHome.click();
			Thread.sleep(2000);
			
			
			
			
			
			
			
			
		}catch(Exception e) {
			System.out.println("Message: "+e.getMessage());
		}
		
		finally {
			if(driver!=null) {
				driver.quit();
			}
		}

	}

}
