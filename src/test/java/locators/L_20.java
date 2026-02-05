package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_20 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://instagram.com/");
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		//before entering
		System.out.println(btn.isEnabled());
		
		driver.findElement(By.name("username")).sendKeys("shi");
		driver.findElement(By.name("password")).sendKeys("shi@123");
		// after entering value
		System.out.println(btn.isEnabled());
	}
	
	//ask?

}
