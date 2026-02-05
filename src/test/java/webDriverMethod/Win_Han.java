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

public class Win_Han {
	public static void main(String[] args) {

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();

	    driver.get("https://www.shoppersstack.com/products_page/17");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Locate and click Compare button (correct way)
	    WebElement compareBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.id("compare"))
	    );

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click()", compareBtn);

	    // Handle window switching
	    String parentWindow = driver.getWindowHandle();
	    Set<String> allWindows = driver.getWindowHandles();

	    for (String window : allWindows) {
	        if (!window.equals(parentWindow)) {
	            driver.switchTo().window(window);
	            break;
	        }
	    }

	    System.out.println("Switched to child window successfully");
	}

}