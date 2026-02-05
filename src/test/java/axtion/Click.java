package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/login/?h1=en");
		Thread.sleep(4000);
		WebElement link = driver.findElement(By.xpath("//span[text()='Log in with Facebook']"));
		
		Actions act=new Actions(driver);
		
		//click(webElement)
		act.click(link).build().perform();
		
		//click()
		act.moveToElement(link).click().build().perform();
	}

}
