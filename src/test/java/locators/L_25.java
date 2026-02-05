package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_25 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.saucedemo.com/v1/");
//		Thread.sleep(4000);
//		driver.findElement(By.id("user-name")).sendKeys("standard_user", Keys.TAB, "secret_sauce",Keys.ENTER);

// 		driver.get("https://www.facebook.com/r.php?entry_point=login");
//		WebElement date = driver.findElement(By.id("day"));
//		date.sendKeys(Keys.ARROW_DOWN);
//		date.sendKeys(Keys.ARROW_DOWN);
//		date.sendKeys(Keys.ARROW_DOWN);
		
		driver.get("https://www:instagram.com/accounts/login/?h1=en");
		Thread.sleep(4000);
		
		WebElement UN = driver.findElement(By.name("username"));
		UN.sendKeys("Adi",Keys.CONTROL+"a");
		UN.sendKeys(Keys.CONTROL+"c");
		UN.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		
	}

}
