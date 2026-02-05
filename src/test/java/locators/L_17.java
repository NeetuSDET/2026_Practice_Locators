package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class L_17 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Wait for username field
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

		// Wait for submit button
		WebElement submitBtn = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='submit']")));

		System.out.println("Button position: " + submitBtn.getLocation());

		Point submitBtnEle = submitBtn.getLocation();
		System.out.println(submitBtnEle.getX());
		System.out.println(submitBtnEle.getY());

		driver.quit();
	}
}
//Button position: (913, 312)
//913
//312