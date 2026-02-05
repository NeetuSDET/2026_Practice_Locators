package locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class L_2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		WebElement srchB = driver.findElement(By.className("lNPl8b"));
		srchB.sendKeys("jeans");
		
		 driver.findElement(By.className("kV1UjG")).click();
//		
//		By mobile = By.className("lNPl8b");
//		 WebElement srchMobile = driver.findElement(mobile);
//		 srchMobile.sendKeys("Mobiles");
//		 
//		 Thread.sleep(2000);
		
		
		 
//		 By search = By.className("kV1UjG");
//		 WebElement srchbutton = driver.findElement(search);
//		 srchbutton.click();
		 driver.close();
	}
}
