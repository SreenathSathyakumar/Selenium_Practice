package Calender;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Example_one {
  @Test
	public void calender() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
	driver.findElement(By.id("datepicker")).click();
	String targetmonth = "Feburary";
	String targetyear = "2026";
	
		
	while(true) {
		String currentmonth  =driver.findElement(By.className("ui-datepicker-month")).getText();
		String currentyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		
		if(targetmonth.equals(currentmonth) && targetyear.equals(currentyear)){
			break;
			
		}
	
		driver.findElement(By.xpath("//span[text()='Next']"));
	}
	
	driver.findElement(By.xpath("//a[@text='14']"));
	
	//driver.quit();
	}
	
	
}
