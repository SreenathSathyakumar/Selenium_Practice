package exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ContextClick {
	@Test
	public void contextclick() {
		ChromeDriver driver = new ChromeDriver()	;
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		WebElement but =driver.findElement(By.xpath("//span[text()='right click me']"));
		Actions act = new Actions(driver);
		act.contextClick(but).perform();
		driver.findElement(By.xpath("//span[text()='Copy']")).click();
		driver.switchTo().alert().accept();
	}
 
}
