package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.co.in");
	
		Actions act = new Actions(driver);

		//contextClick()
		act.contextClick().build().perform();
		
		WebElement link = driver.findElement(By.linkText("Gmail"));
		
		//contextClick(WE)
		act.contextClick(link).perform();
	}

}
