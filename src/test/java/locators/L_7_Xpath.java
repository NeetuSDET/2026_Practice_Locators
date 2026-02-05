package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class L_7_Xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.lenskart.com/");
//		Thread.sleep(5000);
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("raj");
		System.out.println("------------------");
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(5000);
//		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

		System.out.println("------------------");
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(5000);
//		driver.findElement(By.linkText("Log in")).click();
//		WebElement partialtext = driver.findElement(By.xpath("//div[contains(text(),'creating an account')]"));
//		System.out.println(partialtext.getText());
		System.out.println("------------------");

//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(5000);
//		driver.findElement(By.linkText("Log in")).click();
//		driver.findElement(By.xpath("//input[@type='button' and @value='Register']")).click();

		System.out.println("------------------");
		driver.get("https://www.youtube.com/");
		Thread.sleep(5000);
		driver.findElement(By.name("search_query")).sendKeys("arijit song ");
		Thread.sleep(5000);
		driver.findElement(By.className("ytSearchboxComponentSearchButton")).click();

		System.out.println("------------------");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Click search button
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.id("video-title")))
		        .click();

		// Click first video
		WebElement firstVideo = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("(//a[@id='video-title'])[1]")
		        )
		);
		firstVideo.click();


//		driver.findElement(By.xpath(
//				"//a[@id='video-title' and @href='watch?v=O5gwxm3NxFU&list=RDO5gwxm3NxFU&start_radio=1&pp=ygULYXJqaXQgc29uZ3OgBwE%3D']"))
//				.click();
	}

}
