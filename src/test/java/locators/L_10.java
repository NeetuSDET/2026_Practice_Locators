package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_10 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		driver.findElement(By.id("ddate")).click();

		for (;;)
			try {
				driver.findElement(By.xpath("//div[text()='Feb 2026']/../..//li[text()='17']")).click();
			} catch (Exception e) {
				driver.findElement(By.id("img2Nex")).click();
			}

	}
}
