package axtion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPopup {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.naukri.com/");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500).perform();
		driver.findElement(By.id("//button[text()='Upload Resume']")).sendKeys("/Users/rajnishkhatri/Downloads/Copy of DSalgo.pdf");
	}//ask?

}
