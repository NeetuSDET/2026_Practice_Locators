package webDriverMethod;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.shoppersstack.com/products_page/26");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Locate and click Compare button (correct way)
		WebElement compareBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("compare")));
		compareBtn.click();
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click()", compareBtn);
		Thread.sleep(2000);
		String parentId = driver.getWindowHandle();
		Set<String> s = driver.getWindowHandles();
		Iterator<String> itr = s.iterator();
		while (itr.hasNext()) {
			String refid = itr.next();
			driver.switchTo().window(refid);
			String title1 = driver.getTitle();
			System.out.println(title1);

			driver.switchTo().window(parentId);
			String title = driver.getTitle();
			System.out.println(title);
		}
		String FirstWindowHandle = null;
		for (String win : s) {
			driver.switchTo().window(win);
			String title2 = driver.getTitle();
			if (title2.contains("Flipkart.com")) {
				System.out.println(" I  switched to the first child window");
				System.out.println("this window handle is : "+win);
				FirstWindowHandle = win;
				break;
			} else {
				continue;
			}
			
		}
//		driver.quit();
	}

}
