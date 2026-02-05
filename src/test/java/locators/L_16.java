package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_16 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
		
		//ask 16line?
		WebElement cssvalue = driver.findElement(By.xpath("//button[text()='Search']"));
		System.out.println(cssvalue.getCssValue("font-size"));
		System.out.println(cssvalue.getCssValue("color"));
	}

}
