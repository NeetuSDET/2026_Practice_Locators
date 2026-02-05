package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_18 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Rectangle login = driver.findElement(By.name("login")).getRect();
		System.out.println(login.getHeight());
		System.out.println(login.getWidth());
		System.out.println(login.getX());
		System.out.println(login.getY());
	}

}
