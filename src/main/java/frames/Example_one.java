package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Example_one {
	@Test
	public void Clicks() {
		ChromeDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
	String left=	driver.findElement(By.tagName("body")).getText();
	System.out.println(left);
	
	driver.switchTo().parentFrame();
	driver.switchTo().frame(1);
	String middle=	driver.findElement(By.id("content")).getText();
	System.out.println(middle);

	driver.switchTo().defaultContent();
	driver.switchTo().frame(1);
	String bottom=	driver.findElement(By.tagName("body")).getText();
	System.out.println(bottom);

	driver.quit();
}
}