package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L21 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");

		System.out.println("before selecting");
		WebElement poor = driver.findElement(By.id("pollanswers-3"));//radiobtn
		System.out.println(poor.isSelected());
		
		System.out.println("after selecting");
		poor.click();
		System.out.println(poor.isSelected());
//		before selecting
//		false
//		after selecting
//		true
	}

}
