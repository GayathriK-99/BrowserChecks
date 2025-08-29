package BrowserChecks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeCheck {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		if(title.equals("STORE"))
		{
			System.out.println("page landed on correct website");
		}
		else
		{
			System.out.println("page not landed on correct website");
		}
		
		Thread.sleep(5000);
		driver.close();
	}

}
