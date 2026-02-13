package rough;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinksinWebPage {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");

		// Collect all the links in a Webpage using anchor tag
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		for (WebElement link : allLinks) {
			@Nullable
			String url = link.getAttribute("href");
			if (url != null && !url.isEmpty() && !url.isBlank()) {
				if (url.startsWith("http")) {
					try {
						HttpURLConnection conn = (HttpURLConnection) (new URL(url)).openConnection();
						conn.connect();
						int responseCode = conn.getResponseCode();
						if (responseCode >= 400) {
							System.out.println("Link is broken -> " + url);
						} else {
							System.out.println("Link is active -> " + url);
						}
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}

		driver.quit();
	}

}
