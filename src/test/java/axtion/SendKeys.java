package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeys {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		
		WebElement UN = driver.findElement(By.id("_r_6_"));
		Actions act=new Actions(driver);
		
		//sendKeys(Char seq)
		act.click(UN).sendKeys("amruta").perform();
	
		//sendKeys(WE, Char seq)
		act.sendKeys(UN, "sundara").perform();
	}

}
