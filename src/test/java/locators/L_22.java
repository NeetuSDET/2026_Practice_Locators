package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_22 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.swiggy.com/restaurants");

		WebElement link = driver.findElement(By.tagName("a"));
		System.out.println(link.getSize());

		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
//		for (WebElement allLinks : links) {
//			System.out.println(allLinks.getText());
//		}
	}

}
