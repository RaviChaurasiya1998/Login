package selenium_practies;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program5_Input {
	public static void main (String[]args) throws InterruptedException {
		ChromeDriver driver=new  ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");	
		Thread.sleep(2000);
		WebElement inputBox=driver.findElement(By.id("input_text"));
		inputBox.clear();
		Thread.sleep(2000);
		inputBox.sendKeys("Ravi Chaurasiya");
		Thread.sleep(2000);
		List<WebElement>genderList=driver.findElements(By.name("gender"));
		genderList.get(1).click();
	}

}
