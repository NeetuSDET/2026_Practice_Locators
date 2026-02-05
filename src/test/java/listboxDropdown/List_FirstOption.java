package listboxDropdown;

import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class List_FirstOption {

	public static void main(String[] args) {
		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.facebook.com/");
//		driver.findElement(By.linkText("Create new account")).click();
//		WebElement month = driver.findElement(By.id("month"));
//		Select s = new Select(month);
//		WebElement first = s.getFirstSelectedOption();
//		System.out.println(first.getText());

//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.facebook.com/");
//		driver.findElement(By.linkText("Create new account")).click();
//		WebElement date = driver.findElement(By.id("day"));
//		Select s = new Select(date);
//		boolean multi = s.isMultiple();
//		System.out.println(multi);//false
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		WebElement options = driver.findElement(By.id("year"));
		Select s = new Select(options);
		java.util.List<WebElement> count = s.getOptions();
		int number = count.size();
		System.out.println(number);//122
		
		driver.close();
		
	}
		//why its false?
}
