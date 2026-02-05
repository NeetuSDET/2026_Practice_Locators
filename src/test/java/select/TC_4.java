package select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.nykaa.com/");
		List<WebElement> alllink = driver.findElements(By.tagName("a"));
		for(WebElement links:alllink) {
			if(links.getText().contains("Brands")) {
				Thread.sleep(4000);
				links.click();
				break;
			}
		}
	
	
	}

}
