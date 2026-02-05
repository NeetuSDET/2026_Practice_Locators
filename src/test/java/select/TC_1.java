package select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Jewelry")).click();
		WebElement button = driver.findElement(By.xpath("//a[text()='Create Your Own Jewelry']/../..//input[@type='button']"));
		System.out.println(button.getCssValue("background"));
		button.click();

	}

}
