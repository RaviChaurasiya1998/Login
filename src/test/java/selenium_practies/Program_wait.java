package selenium_practies;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class Program_wait {
	public static void main(String[]args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		driver.manage().window().maximize();		
		driver.get("https://www.engineerdiaries.com/selenium");
		
		
		
	}

}
