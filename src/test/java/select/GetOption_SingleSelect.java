package select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOption_SingleSelect {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement date = driver.findElement(By.id("day"));
		Select sel1=new Select(date);
		List<WebElement> allOptions = sel1.getOptions();
		for(WebElement ele: allOptions) {
			System.out.println(ele.getText());
		}
	}

}
