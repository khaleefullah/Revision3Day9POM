package rough;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CollectAllLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.alaskatrips.com");

		List<WebElement> links = driver.findElements(By.tagName("a"));

		for (WebElement link : links) {
			String url = link.getAttribute("href");
			if (url.startsWith("http") || url.startsWith("https")) {
				HttpURLConnection conn = (HttpURLConnection) (new URL(url).openConnection());
				conn.connect();
				int responseCode = conn.getResponseCode();
				conn.disconnect();

				if (responseCode >= 400) {
					System.out.println("Link is broken : " + url);
					
				} else {
					System.out.println("Link is valid : " + url);
					
				}
			}

		}

		// Validate the links

		driver.quit();
	}

}
