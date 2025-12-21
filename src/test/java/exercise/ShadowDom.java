package exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShadowDom {
@Test
	public void shadow() {
	ChromeDriver driver =new ChromeDriver();
	driver.get("https://letcode.in/shadow");
	
	WebElement shadowhost = driver.findElement(By.id("open-shadow"));
	SearchContext shadowroot = shadowhost.getShadowRoot();
	
	shadowroot.findElement(By.cssSelector("#fname")).sendKeys("inserted");
	
	
	}
	
}
