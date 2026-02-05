package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmount {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions act = new Actions(driver);
//		scrollByAmount
		act.scrollByAmount(0, 1000).perform();
		
//		scrollToElement
		WebElement link = driver.findElement(By.linkText("My account"));
		act.scrollToElement(link).perform();
	}

}
