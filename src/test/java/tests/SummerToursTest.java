package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SummerToursPage;

public class SummerToursTest extends BaseTest{

	HomePage homePage;
	SummerToursPage summerToursPage;
	
	@Test
	public void winterToursTest() throws InterruptedException{
		System.out.println("SummerToursTest - started "+"Thread ID: " + Thread.currentThread().getId());
		homePage = new HomePage();
		summerToursPage = homePage.goToSummerToursPage();
		summerToursPage
			.enterName("Amanullah Akbar Ali")
			.enterEmail("amanullah.ali@gmail.com")
			.enterPhone("9943357865")
			.enterMessage("Hello all, this is Amanullah from Erode");
		System.out.println("SummerToursTest - completed "+"Thread ID: " + Thread.currentThread().getId());
	}
}
