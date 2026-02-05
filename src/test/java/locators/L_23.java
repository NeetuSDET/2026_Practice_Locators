package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_23 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		List<WebElement> link = driver.findElements(By.tagName("a"));

		for (WebElement allLinks : link) {
			System.out.println(allLinks.getText());//i dint get text
			if(allLinks.getText().contains("About Us")) {
				Thread.sleep(4000);
				break;
			}
		}
	}

}
