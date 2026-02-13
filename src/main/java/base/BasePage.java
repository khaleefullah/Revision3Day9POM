package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import core.DriverFactory;

public class BasePage {
	
	protected WebDriver driver;
	
	public BasePage() {
		this.driver = DriverFactory.getDriver();
		PageFactory.initElements(driver, this);
		System.out.println("BasePage cons called "+"Thread ID: " + Thread.currentThread().getId());
	}

}
