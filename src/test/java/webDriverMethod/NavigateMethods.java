package webDriverMethod;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigateMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/17");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Locate and click Compare button (correct way)
		WebElement compareBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("compare")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", compareBtn);
		
		String parentId = driver.getWindowHandle();
		Set<String> childId = driver.getWindowHandles();

		childId.remove(parentId);
		for (String id : childId) {
			Thread.sleep(2000);
			driver.switchTo().window(parentId);
			String title=driver.getTitle();
			System.out.println(title);
		}

		// driver.navigate().to("https://www.youtube.com/");
//	Thread.sleep(2000);
//	driver.navigate().to("https://open.spotify.com/");
//	driver.navigate().back();
//	Thread.sleep(2000);
//	driver.navigate().forward();
//	Thread.sleep(2000);
//	driver.navigate().refresh();
		driver.quit();
	}

}
