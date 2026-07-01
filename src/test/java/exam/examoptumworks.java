package exam;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class examoptumworks {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.demoblaze.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("Laptops")).click();
		
		driver.findElement(By.id("Sony viao i5")).click();
		
		driver.findElement(By.id("Add to cart")).click();
		
		driver.findElement(By.id("alertButton")).click();
	        Alert alert = driver.switchTo().alert();
	        alert.accept();
	        
		driver.findElement(By.id("Place Order")).click(); 
		
	
		
		driver.close();
		

	}

}
