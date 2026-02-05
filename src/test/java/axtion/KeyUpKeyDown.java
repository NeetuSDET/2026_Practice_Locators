package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyUpKeyDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		Actions act=new Actions(driver);
		WebElement value = driver.findElement(By.id("small-searchterms"));
		act.click(value).keyDown(Keys.SHIFT).sendKeys("mobile").keyUp(Keys.SHIFT).perform();
	}

}
