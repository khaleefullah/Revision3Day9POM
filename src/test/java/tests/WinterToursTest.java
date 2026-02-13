package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.WinterToursPage;

public class WinterToursTest extends BaseTest{
	
	HomePage homePage;
	WinterToursPage winterToursPage;
	
	@Test
	public void winterToursTest() throws InterruptedException{
		System.out.println("WinterToursTest - Started "+"Thread ID: " + Thread.currentThread().getId());
		homePage = new HomePage();
		winterToursPage = homePage.goToWinterToursPage();
		winterToursPage
			.enterName("Khaleefullah Akbar Ali")
			.enterEmail("khaleefullah.ali@gmail.com")
			.enterPhone("9791253589")
			.enterMessage("Hello all, this is Khaleefullah from Chennai");
		System.out.println("WinterToursTest - completed "+"Thread ID: " + Thread.currentThread().getId());
	}

}
