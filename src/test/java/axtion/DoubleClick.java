package axtion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		/*driver.get("https://testpages.herokuapp.com/pages/interaction/javascript-events/");
		WebElement link = driver.findElement(By.id("ondoubleclick"));

		Actions act = new Actions(driver);

		// doubleclick()
		act.moveToElement(link).doubleClick().build().perform();

		// doubleclick(WE)
		act.doubleClick(link).build().perform();
*/
	}

}


//https://www.selenium.dev/selenium/web/mouse_interaction
