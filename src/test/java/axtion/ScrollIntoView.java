package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollIntoView {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.worldometers.info/geography/flags-of-the-world/");
		Thread.sleep(4000);
		WebElement India = driver.findElement(By.xpath("//img[@src='/img/flags/small/tn_in-flag.gif']"));
		JavascriptExecutor js =(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].scrollIntoView(true)", India);
		js.executeScript("arguments[0].scrollIntoView(false)", India);
	}
}
