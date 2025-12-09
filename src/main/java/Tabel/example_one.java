package Tabel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class example_one {
@Test
	public void tabel() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/tables");
		String targetname = "Bach";
		/*
		 * String
		 * xpath="//table[@id='table1']//TD[text()='Bach']/following-sibling::td[3]";
		 * 
		 * 
		 * System.out.println(driver.findElement(By.xpath(xpath)).getText());
		 */
		
		WebElement tabel = driver.findElement(By.id("table1"));
		List<WebElement> rows = tabel.findElements(By.tagName("tr"));
		System.out.println(rows.size());
		
		for(WebElement row: rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));
			if (cols.size() > 0) {
			String name = cols.get(0).getText();
if(targetname.equals(name)) {
	String due = cols.get(3).getText();
	System.out.println(due);
	
	driver.quit();

}}
		}
	}
	
	
}
