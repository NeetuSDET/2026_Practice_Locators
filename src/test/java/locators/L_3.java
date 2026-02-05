package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class L_3 {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.instagram.com/");

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

	        // Wait for username field
	        WebElement user = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
	        );
	        user.sendKeys("admin");

	        // Wait for password field
	        WebElement pass = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
	        );
	        pass.sendKeys("pass@123");

//	        driver.quit();
	}

}
//InvalidSelectorException classname is in alphanumeric it s dynamic in nature       // type exception then I took diff locator // org.openqa.selenium.NoSuchElementException
//time out exception   //no such elementexception
//org.openqa.selenium.InvalidSelectorException