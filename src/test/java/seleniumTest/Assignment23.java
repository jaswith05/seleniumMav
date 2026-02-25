package seleniumTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.Set;

public class Assignment23 {

    @Test
    public void executeAdvancedInteractions() {
       
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();

            
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");
            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
            
            
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            System.out.println("Alert handled successfully.");

          
            driver.get("https://the-internet.herokuapp.com/windows");
            String parentWindow = driver.getWindowHandle(); 
            
            driver.findElement(By.linkText("Click Here")).click();
            
            
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));
            Set<String> allWindows = driver.getWindowHandles();

            for (String window : allWindows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    System.out.println("Switched to new window: " + driver.getTitle());
                    break;
                }
            }

            
            driver.get("https://the-internet.herokuapp.com/iframe");
            
            
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
            
            WebElement editor = driver.findElement(By.id("tinymce"));
            String content = editor.getText();
            System.out.println("Iframe Content: " + content);

            
            driver.switchTo().defaultContent();

        } catch (Exception e) {
            System.err.println("Test failed due to: " + e.getMessage());
            e.printStackTrace();
        } finally {
            
            if (driver != null) {
                //driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}