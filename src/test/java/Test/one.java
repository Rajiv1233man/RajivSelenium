package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class one {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java/4.40.0");
		
		String act_title = driver.getTitle();
		if(act_title.equals("Selenuim Java")) {
			System.out.println("Passes");
		}
		else {
			System.out.println("failed");
			
		
		}
	}
	

}
