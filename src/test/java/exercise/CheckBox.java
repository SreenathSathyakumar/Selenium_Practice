package exercise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CheckBox {
	@Test
	public void aceck_abd_uncheck() {
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
	List<WebElement> checkBoxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement checkbox : checkBoxes) {
			boolean isChecked = checkbox.isSelected();
			
			if (isChecked) {
				checkbox.click(); // Uncheck it if it's checked
	        }
	     
	    // Condition: For all other boxes, we want them CHECKED
	    else {
	        if (!isChecked) {
	        	checkbox.click(); // Check it if it's unchecked
	        }
		}
		
		
	}

}}
