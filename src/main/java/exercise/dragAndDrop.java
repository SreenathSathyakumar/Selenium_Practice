package exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
@Test
public class dragAndDrop {
	
	public void draganddrop() {
		ChromeDriver driver = new ChromeDriver();
driver.get("https://jqueryui.com/droppable/");
WebElement frame= driver.findElement(By.className("demo-frame"));
driver.switchTo().frame(frame);

WebElement source = driver.findElement(By.id("draggable"));
WebElement destination = driver.findElement(By.id("droppable"));
	
Actions act = new Actions(driver);
act.dragAndDrop(source, destination).build().perform();


	
	}

}
