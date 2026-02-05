package select;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(6000);
		driver.findElement(By.name("q")).sendKeys("books");
		Thread.sleep(6000);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(6000);
		driver.findElement(By.xpath("//a[contains(text(),'PW JEE Main 7 Years (2019 - 2025) Physics All 144 Shift...')]")).click();
		
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		
		for(String ele: child) {
			driver.switchTo().window(ele);
			Thread.sleep(4000);
			String price = driver.findElement(By.xpath("//div[text()='₹436']")).getText();
			System.out.println(price);
		}
	}

}
