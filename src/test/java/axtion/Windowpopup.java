package axtion;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Windowpopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(4000);
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		for(String ele: child) {
			driver.switchTo().window(ele);
			Actions act=new Actions(driver);
			WebElement UN = driver.findElement(By.xpath("//span[text()='Email or phone number']"));
			WebElement pass = driver.findElement(By.xpath("//span[text()='Password']"));
			act.click(UN).sendKeys("amruta").perform();
			act.click(pass).sendKeys("amruta1233").perform();
			Thread.sleep(4000);
			driver.close();
			
		}
	}

}
