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

import org.openqa.selenium.interactions.Actions;

public class CheckBoxScript {

	public static void main(String[] args) {
		
		WebDriver driver= new EdgeDriver();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10)); 
		
		try {
			driver.manage().window().maximize();
			
			driver.get("https://the-internet.herokuapp.com/checkboxes");
			
			List<WebElement> chekeditems=driver.findElements(By.xpath("//*[@id=\"checkboxes\"]/input"));
			
			int count=0;
			
			for(WebElement cb:chekeditems) {
			
				if(!cb.isSelected()) {
					cb.click();
				}
				
			}
			
			for(WebElement cb: chekeditems) {
				if(cb.isSelected()) {
					count+=1;
				}
			}
			System.out.println("count: "+count);
			
		} catch(Exception e) {
			System.out.println("Message: "+e.getMessage());
		}
		
		
		
		

	}

}
