package base;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import core.DriverFactory;

public class BaseTest {
	
	
	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver("chrome");
		DriverFactory.getDriver().get("https://www.alaskatrips.com");
		System.out.println("BaseTest-setup : "+"Thread ID: " + Thread.currentThread().getId()+"| Time: " + LocalDateTime.now()
        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS")));
	}

	@AfterMethod
	public void teardown() {
		DriverFactory.quitDriver();
		System.out.println("BaseTest-teardown : "+"Thread ID: " + Thread.currentThread().getId()+"| Time: " + LocalDateTime.now()
        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS")));
	}

}
