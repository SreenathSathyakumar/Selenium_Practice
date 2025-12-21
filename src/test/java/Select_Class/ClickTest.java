package Select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ClickTest {
	@Test
public void Clicks() {
	ChromeDriver driver =new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.tutorialspoint.com/selenium/practice/buttons.php");
	WebElement b=driver.findElement(By.xpath("//Button[@class='btn btn-primary']"));
	
	WebElement db=driver.findElement(By.xpath("//Button[@class='btn btn-success']"));
	
	Actions action = new Actions(driver);
	
	action.click(b).build().perform();
	
	
	
}
}
