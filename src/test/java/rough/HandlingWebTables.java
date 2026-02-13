package rough;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWebTables {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/table");

		// 1. Find the table

		WebElement table = driver.findElement(By.id("simpletable"));

		// 2. Get all headers

		List<WebElement> headers = table.findElements(By.tagName("th"));

		// 3. Get the header name and set the index

		int firstNameIndex = -1;
		int lastNameIndex = -1;
		int emailAddIndex = -1;
		int presentAbsentIndex = -1;

		for (int index = 0; index < headers.size(); index++) {
			String colName = headers.get(index).getText();

			if (colName.equalsIgnoreCase("First name")) {
				firstNameIndex = index;
			}
			if (colName.equalsIgnoreCase("Last name")) {
				lastNameIndex = index;
			}
			if (colName.equalsIgnoreCase("Email address")) {
				emailAddIndex = index;
			}
			if (colName.equalsIgnoreCase("Present/Absent")) {
				presentAbsentIndex = index;
			}

		}

		// 4. Get all rows

		List<WebElement> rows = table.findElements(By.tagName("tr"));

		// 5. Get all columns

		for (WebElement row : rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));

			// Find the cell value based on the column value

			if (cols.size() > 0 && cols.get(firstNameIndex).getText().equalsIgnoreCase("Iron")) {
				String email = cols.get(emailAddIndex).getText();
				System.out.println("Email Address is : " + email);
			}

		}

		driver.quit();
	}

}
