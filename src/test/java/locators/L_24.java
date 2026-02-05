package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_24 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone");
		Thread.sleep(4000);
		List<WebElement> autosuggestion = driver.findElements(By.xpath("//ul[@class='GZVzXz GFxnd4']/li"));
	
		for(WebElement ele: autosuggestion) {
			System.out.println(ele.getText());
			if(ele.getText().equals("iphone 13")) {
				ele.click();
				break;
			}
		}
	}

}
