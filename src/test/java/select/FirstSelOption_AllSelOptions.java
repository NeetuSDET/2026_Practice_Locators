package select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FirstSelOption_AllSelOptions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		WebElement cars = driver.findElement(By.name("cars"));

		Select sel1 = new Select(cars);

		// select
		sel1.selectByVisibleText("Saab");
		Thread.sleep(4000);
		sel1.selectByVisibleText("Opel");
		Thread.sleep(4000);
		
		//getFirstSelectOption
		WebElement FSO = sel1.getFirstSelectedOption();
		System.out.println(FSO.getText());
		
		//getAllSelectOptions
		List<WebElement> ASO = sel1.getAllSelectedOptions();
		for(  WebElement ele:ASO) {
			System.out.println(ele.getText());
		}
	}

}
//Saab
//Saab
//Opel
