package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_Assign_2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		String str = driver.getTitle();

		if(str.equalsIgnoreCase("orangehrm"))
		{
			System.out.println("webpage dispalyed");
		}else {
			System.out.println("webpage nt displayed");
		}
		
//		driver.close();
		driver.quit();
	}

}
