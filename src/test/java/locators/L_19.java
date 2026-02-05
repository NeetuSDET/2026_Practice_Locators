package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_19 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement src = driver.findElement(By.id("small-searchterms"));
//		System.out.println(src.getDomAttribute("value"));
//		System.out.println(src.getDomProperty("value"));
//		
//		src.sendKeys("Mobile");
//		System.out.println(src.getDomAttribute("value"));
//		System.out.println(src.getDomProperty("value"));
//		Search store
//		Search store
//		Search store
//		Mobile
		System.out.println(src.isDisplayed());//true
		src.sendKeys("books");
		
	}

}
