package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivision {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.us/");
		Thread.sleep(4000);
		driver.findElement(By.id("ddate")).click();
		driver.findElement(By.id("trd_5_20/02/2026")).click();
		
	}

}
