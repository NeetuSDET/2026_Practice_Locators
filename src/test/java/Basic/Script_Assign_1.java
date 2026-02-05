package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_Assign_1 {

	public static void main(String[] args) {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//open website
		driver.get("https://www.exlservice.com/about/contact-us");
	
		String str = driver.getTitle();
		if(str.contains("Leading")) {
			System.out.println("EXL page is displayed");
		}else {
			System.out.println("WebPage nt disp[layed");
		}
		
//		String Title = driver.getTitle();
		
//		System.out.println(Title);//Leading the change in sustainability | EXL
//		close parent window
		driver.close();
//		close server
		driver.quit();
	}

}
