package exercise;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ArraySort {
	@Test
public void sort() {
	ChromeDriver driver =new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

driver.switchTo().alert().accept();
	List<WebElement> element =driver.findElements(By.className("inventory_item_name "));
	
	List<String> elements = new ArrayList<>();
	
	for(WebElement ele :element ) {
		String Javaelement = ele.getText();
		elements.add(Javaelement);
	}
	
	List<String>Sortedarray = new ArrayList<>(elements);
	Collections.sort(Sortedarray);
	
	if(elements.equals(Sortedarray)) {
		System.out.println("List is sorted");
	}
	else{
		System.out.println("List is sorted");

	}
	//uploaded
}
}
