package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Example_two {
	@Test
	public void frames() {
ChromeDriver driver = new ChromeDriver();
driver.get("https://ui.vision/demo/webtest/frames/");

WebElement frame1 = driver.findElement(By.cssSelector("frame[src='frame_1.html']"));
driver.switchTo().frame(frame1);
driver.findElement(By.name("mytext1")).sendKeys("I AM HERE TO WIN");
driver.switchTo().defaultContent();
WebElement frame2 = driver.findElement(By.cssSelector("frame[src='frame_2.html']"));
driver.switchTo().frame(frame2);

driver.findElement(By.name("mytext2")).sendKeys("I AM HERE TO WIN");
//driver.quit();
}
}