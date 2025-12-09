package exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Set;

public class WindowHandle {
	@Test
public void windowHandling() {
	ChromeDriver driver = new ChromeDriver();
driver.get("https://the-internet.herokuapp.com/windows");
String parentwindow = driver.getWindowHandle();
driver.findElement(By.linkText("Click Here")).click();

Set<String> handles = driver.getWindowHandles();
System.out.println(handles);

for(String handle : handles) {
	if(!handle.equals(parentwindow)) {
		driver.switchTo().window(handle);
	}
}

System.out.println(driver.getTitle());

driver.switchTo().window(parentwindow);


}
	
}
