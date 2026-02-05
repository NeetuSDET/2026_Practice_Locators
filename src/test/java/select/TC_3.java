package select;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/18");
		Thread.sleep(4000);
		driver.findElement(By.id("compare")).click();
		String parentid = driver.getWindowHandle();
		Set<String> childid = driver.getWindowHandles();
		childid.remove(parentid);
		for(String ele:childid) {
			String title = driver.getTitle();
			if(title.contains("Online Shopping Site for Mobiles")) {
				Thread.sleep(4000);
				driver.close();
			}
		}
	}

}
