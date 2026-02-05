package select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleSelect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		WebElement cars = driver.findElement(By.name("cars"));
		
		Select sel1=new Select(cars);
		
		//select
		sel1.selectByVisibleText("Saab");
		Thread.sleep(4000);
		sel1.selectByVisibleText("Opel");
		Thread.sleep(4000);
		
		//deselect
		sel1.deselectByVisibleText("Saab");
		Thread.sleep(4000);
		sel1.deselectByVisibleText("Opel");
		Thread.sleep(4000);
		
		//sel1.deselectAll();
		
		
	}

}
