package Select_Class;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class keyAction {
	public void hover() {
		ChromeDriver driver= new ChromeDriver()	;
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5) );
		
		
		
	}
}
