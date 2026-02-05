package axtion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.dream11.com/");
		//frame(index)
		//driver.switchTo().frame(0);
		
		//frame(String/id)
		//driver.switchTo().frame("send-sms-iframe");
	
		//frame(WE)
		WebElement iframe = driver.findElement(By.id("send-sms-iframe"));
		driver.switchTo().frame(iframe);
		driver.findElement(By.id("regEmail")).sendKeys("12345678902");
		
	}

}
