package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_13 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.vtiger.com/vtigercrm/");
		WebElement UN = driver.findElement(By.name("username"));
		WebElement PW = driver.findElement(By.name("password"));
		UN.clear();
		PW.clear();
		Thread.sleep(4000);
		UN.sendKeys("amruta");
		PW.sendKeys("12345678");
		driver.findElement(By.xpath("//button[text()='Sign in']")).submit();
	}

}//ask?
