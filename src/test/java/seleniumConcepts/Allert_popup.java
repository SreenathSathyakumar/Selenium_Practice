package seleniumConcepts;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Allert_popup {
	@Test
	public void alert() {
		
		ChromeDriver driver= new ChromeDriver()	;
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		
		WebElement l=driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		l.click();
		Alert alert = driver.switchTo().alert(); 
		boolean s=alert.getText().equalsIgnoreCase("Hello world!");
		System.out.println(s);
		alert.accept();
		
}}
