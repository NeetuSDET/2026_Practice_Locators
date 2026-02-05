package axtion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.name("q")).sendKeys("iphone");
		Thread.sleep(2000);
		List<WebElement> list = driver.findElements(By.xpath("//ul[contains(@class,'GZVzXz GFxnd4')]/li"));
		Thread.sleep(6000);
		int count = list.size();
		System.out.println(count);
		for(WebElement rv :list)
		{
			System.out.println(rv.getText());
		}
	}


}
/*
 8
iphone 15
in Mobiles
iphone 17
in Mobiles
iphone 16
iphone 17 pro
iphone 15 plus
iphone 16 pro
iphone 13 5g
iphone 13
 */
