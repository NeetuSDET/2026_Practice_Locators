package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_1 {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");

		Thread.sleep(2000);
		
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys("iphone");
		WebElement srchIcon = driver.findElement(By.id("nav-search-submit-button"));
		srchIcon.click();
//		or
//		driver.findElement(By.id("nav-search-submit-button")).click();
		
//		By searchbox = By.id("twotabsearchtextbox");
//		
//		WebElement srchBox = driver.findElement(searchbox);
//		srchBox.sendKeys("Iphone Mobiles");

//		By searchicon = By.id("nav-search-submit-button");
//		WebElement srchIcon = driver.findElement(searchicon);
//		srchIcon.click();
		
		
	}

}
