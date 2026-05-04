package selenium_practies;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_form {
	public static void main(String[]args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		List<WebElement> checkBoxes = driver.findElements(By.name("programmingLang"));
		checkBoxes.get(0).click();
		Thread.sleep(2000);
		checkBoxes.get(4).click();
		
	}

}
