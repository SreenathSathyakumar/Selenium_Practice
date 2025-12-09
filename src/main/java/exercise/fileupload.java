package exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class fileupload {

	@Test
public void uploadfile () {
	ChromeDriver driver =new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/upload");
	String filepath = "D:\\Sreenath\\CODING ANSWER SHEET ALL.pdf";
	driver.findElement(By.id("file-upload")).sendKeys(filepath);
	
	}

}
