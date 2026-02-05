package select;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class singleSelect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

//		WebElement month = wait.until(ExpectedConditions.elementToBeClickable(By.id("compare")));
//		month.click();

		WebElement month = driver.findElement(By.id("month"));
		Select sel2 = new Select(month);
		sel2.selectByIndex(10);

		Thread.sleep(2000);

		
		WebElement date = driver.findElement(By.id("day"));
		Select sel1=new Select(date);
		sel1.selectByValue("5");
		Thread.sleep(2000);
		

	
		WebElement year = driver.findElement(By.id("year"));
		Select sel3=new Select(year);
		sel3.selectByVisibleText("2026");
		Thread.sleep(2000);
		
		System.out.println(sel3.isMultiple());

	}

}
