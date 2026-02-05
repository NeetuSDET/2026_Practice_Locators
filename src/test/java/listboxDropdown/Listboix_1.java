package listboxDropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listboix_1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		
		//Approach 3
		//step1: identify element with findElement
		WebElement month = driver.findElement(By.id("month"));
		//step2: create an object for select class
		Select s = new Select(month);
		//step3:select
		s.selectByIndex(5);
		
		Thread.sleep(2000);
		WebElement day = driver.findElement(By.id("day"));
		Select s1 = new Select(day);
		s1.selectByValue("16");
		
		
		Thread.sleep(2000);
		WebElement year = driver.findElement(By.id("year"));
		Select s2 = new Select(year);
		s2.selectByVisibleText("2016");
		
		
		
		

		
	}

}
