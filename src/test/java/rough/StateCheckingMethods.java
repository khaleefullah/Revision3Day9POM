package rough;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/*
 * isDisplayed(), isEnabled() and isSelected() are state-checking methods and are used to check the current condition or
 * state of the element.
 * isDisplayed is used to check whether the element is visible on the UI. true -> visible, false -> element is hidden
 * isEnabled is used to check whether the element is enabled (clickable/editable). true -> enabled, false -> disabled
 * isSelected is used to check whether a checkbox or radio-button is selected or not.
 * 
 */

public class StateCheckingMethods {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://omayo.blogspot.com/");
		
		Actions actions = new Actions(driver);
		actions.scrollByAmount(0, 600).perform();
		
		// isDisplayed()
		
		WebElement element1 = driver.findElement(By.id("hbutton"));
		
		if(element1.isDisplayed()) {
			System.out.println("Element is visible");
		} else {
			System.out.println("Element is not visible");
		}
		
		// isEnabled() method
		
		//WebElement element2 = driver.findElement(By.xpath("//button[normalize-space()='LogIn']")); // enabled
		WebElement element2 = driver.findElement(By.cssSelector("#but1"));
		
		if(element2.isEnabled()) {
			System.out.println("Element is enabled");
		}else {
			System.out.println("Element is not enabled");
		}
		
		// isSelected()
		
		//WebElement element3 = driver.findElement(By.cssSelector("#checkbox1")); // selected
		WebElement element3 = driver.findElement(By.cssSelector("#checkbox2"));
		
		if(element3.isSelected()) {
			System.out.println("Element is selected");
		}else {
			System.out.println("Element is not selected");
		}
		
		driver.quit();
	}

}
