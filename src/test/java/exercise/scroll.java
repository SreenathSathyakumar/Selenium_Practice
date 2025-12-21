package exercise;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class scroll {
	@Test
public void scrolling() {
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/infinite_scroll");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9)) ;
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	//js.executeScript("window.scrollBy(0,5000)");
	js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
}
}
