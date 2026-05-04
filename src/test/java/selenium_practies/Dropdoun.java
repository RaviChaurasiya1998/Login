package selenium_practies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdoun {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver =new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement countryTag=driver.findElement(By.id("country"));
		
		Select selectcountry=new Select(countryTag);
		Thread.sleep(2000);
		selectcountry.selectByIndex(12);
		Thread.sleep(2000);
		selectcountry.selectByValue("china");
		Thread.sleep(2000);
		selectcountry.selectByVisibleText("Japan");
		Thread.sleep(2000);
		countryTag.sendKeys("Egept");
		Thread.sleep(2000);
		//Date Tag
		driver.findElement(By.id("date")).sendKeys("24-02-2024");
		
		System.out.println(driver.getTitle());

		
	}

}
