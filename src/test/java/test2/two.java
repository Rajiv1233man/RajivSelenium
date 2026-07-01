package test2;

public class two {

	public static void main(String[] args) {
		import org.openqa.selenium.*;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.Select;
		import java.time.Duration;

		public class BasicSeleniumRevision {
		    public static void main(String[] args) throws InterruptedException {

		        // 1. Open Browser
		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
		        WebDriver driver = new ChromeDriver();

		        // 2. Open Page
		        driver.get("https://example.com");

		        // 3. Maximize
		        driver.manage().window().maximize();

		        // 4. Wait Time (Implicit Wait)
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		        // 5. Find Elements + Enter Text
		        driver.findElement(By.id("username")).sendKeys("myusername");
		        driver.findElement(By.name("password")).sendKeys("mypassword");

		        // 6. Click Button
		        driver.findElement(By.id("login")).click();

		        // 7. Dropdown Handling
		        Select dropdown = new Select(driver.findElement(By.id("country")));
		        dropdown.selectByVisibleText("India");

		        // 8. Alert Handling
		        driver.findElement(By.id("alertButton")).click();
		        Alert alert = driver.switchTo().alert();
		        alert.accept();   // OK button

		        // 9. Close Browser
		        driver.close();
		    }
		}

	}

}
