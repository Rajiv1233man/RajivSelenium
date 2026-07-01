package day1;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {

	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		FileInputStream fis = new FileInputStream(null);
		
		XSSFWorkbook work = new XSSFWorkbook(fis);
		
		String Username = ExcelUtil.getusername();
		String password = ExcelUtil.getpassword();
		
		driver.findElement(By.id("username"));
		driver.findElement(By.id("password"));
		
		driver.findElement(By.id("loginclick")).click();
		
		
		
		
		
	}

}
