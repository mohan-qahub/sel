package hii;

import org.openqa.selenium.chrome.ChromeDriver;

public class c {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", 
				"C:\\Users\\mohan\\eclipse-workspace\\Selenium_First\\drivers\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElementByName("username").sendKeys("Admin");
		
		driver .findElementByName("password").sendKeys("admin123");
		driver.quit();
		
		
		
		

	}

}
