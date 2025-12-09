package exercise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
@Test
public class Click_suggesion {

	public void example() {
	ChromeDriver driver = new ChromeDriver();
	
	driver.get("https://www.google.com/");
	driver.findElement(By.name("q")).sendKeys("Selenium");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	
	List <WebElement> suggessions=driver.findElements(By.xpath("//ul[@role='listbox']//li//span"));
	
	for(WebElement options:suggessions ) {
		System.out.println(options.getText());
		if(options.getText().equalsIgnoreCase("Selenium Webdriver"))
		{
			
			options.click();
		}
	}
	}
}
