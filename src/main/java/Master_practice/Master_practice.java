package Master_practice;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Master_practice {
@Test
	public void practice()   {
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.xpath("//input[@value='radio2']")).click();
		
		
		  driver.findElement(By.id("autocomplete")).sendKeys("ind");
		  
		List<WebElement> options =  driver.findElements(By.cssSelector(".ui-menu-item div"));
		  System.out.println(options);
		  for(WebElement option : options) {
			  if(option.getText().equalsIgnoreCase("india")) {
				  option.click();
			  }
		  }
		  
		  WebElement dropdown=  driver.findElement(By.id("dropdown-class-example"));
		  Select opt = new Select(dropdown);
		  opt.selectByIndex(2);
		  
		  
		  
		List  <WebElement> checkbox=  driver.findElements(By.id("checkbox-example"));
		/*
		 * for(WebElement optn : checkbox ) { System.out.println(optn.getText());
		 * if(optn.getAttribute("value").equalsIgnoreCase("option1")){ optn.click();
		 * 
		 * } }
		 */
		
		driver.findElement(By.id("openwindow")).click();
		String ParentHandle = driver.getWindowHandle();
		
		Set<String> AllHandles = driver.getWindowHandles();
		
		for(String handle: AllHandles) {
			if(!ParentHandle.equals(handle)) {
				driver.switchTo().window(handle);
				
				System.out.println("Switched to child window"+ driver.getTitle());
				driver.close();
			}
		}
		
		driver.switchTo().window(ParentHandle);
		System.out.println("Switched to parent window"+driver.getTitle());
		

		
		driver.findElement(By.id("name")).sendKeys("remo");
		driver.findElement(By.id("alertbtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
		List<WebElement> prices =driver.findElements(By.xpath("//table[@name='courses']//tr//td[3]"));
		int sum=0;
		
		for(WebElement price : prices ) {
			
			sum = sum + Integer.parseInt(price.getText()) ;
			
		}
		System.out.println("cost:"+sum);
		
		Actions act = new Actions(driver);
		WebElement hov = driver.findElement(By.id("mousehover"));
		act.moveToElement(hov).build().perform();
		driver.findElement(By.xpath("//a[text()='Top']")).click();
		
		
		WebElement frm = driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
		driver.switchTo().frame(frm);
		
		driver.findElement(By.xpath("//a[text()='Check my Portfolio']")).click();
	}













}
