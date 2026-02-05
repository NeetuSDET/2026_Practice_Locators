package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
		driver.findElement(By.id("password")).sendKeys("savitha");
		WebElement eye = driver.findElement(By.xpath("//button//img[@class='ng-star-inserted']"));
		
		Actions act = new Actions(driver);
		
		//clickAndHold(WE)
		act.clickAndHold(eye).perform();
		Thread.sleep(3000);
		
		//release
		act.release().perform();
	}

}
