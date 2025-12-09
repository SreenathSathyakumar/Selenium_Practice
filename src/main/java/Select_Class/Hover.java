package Select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Hover {
	@Test

	public void hover() {
	ChromeDriver driver= new ChromeDriver()	;
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5) );
	
	WebElement button = driver.findElement(By.xpath("//Button[@id='mousehover']"));
	
	
	JavascriptExecutor execuiter = (JavascriptExecutor) driver;
	execuiter.executeScript("window.scrollBy(0,900)","");
//	execuiter.executeScript("window.scrollBy(0,document.body.scrollHeight)","");
	Actions action = new Actions(driver);
	
	action.clickAndHold(button).build().perform();

	
	//driver.quit();
}
}