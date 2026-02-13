package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage{
	
	public HomePage() {
		super();
		System.out.println("HomePage cons called "+"Thread ID: " + Thread.currentThread().getId());
	}
	
	@FindBy (linkText="Alaska Winter Tours")
	private WebElement winterToursMenu;
	
	@FindBy (linkText="Summer Tours")
	private WebElement summerToursMenu;
	
	public WinterToursPage goToWinterToursPage() {
		winterToursMenu.click();
		return new WinterToursPage();
	}
	
	public SummerToursPage goToSummerToursPage() {
		summerToursMenu.click();
		return new SummerToursPage();
	}

}
