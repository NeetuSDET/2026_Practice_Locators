package locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_15 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://actitime.com/");
		WebElement button = driver.findElement(By.linkText("Try actiTIME for Free"));
		System.out.println(button.getTagName());//a
	}

}
