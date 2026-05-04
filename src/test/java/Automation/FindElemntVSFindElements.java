package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElemntVSFindElements {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		//findElement ()  ------->Return the single webElement 
		//1
	// WebElement searchbox=driver.findElement(By.xpath("//input[@id='small-searchterms']"));
	// searchbox.sendKeys("Ravi Chaurasiya");
		//2
	WebElement ele=driver.findElement(By.xpath("//section[@class='footer-upper']//a"));
	//System.out.println(ele.getText());
		
			//findElement () ----->  Return multiple  web element 
		
	//	List<WebElement> links=driver.findElements(By.xpath("//section[@class='footer-upper']//a"));
	//	System.out.println("Number of element capture: " +links.size());
		
		
	List<WebElement> links=driver.findElements(By.xpath("//section[@class='footer-upper']//a"));
	System.out.println("Number of element capture: " +links.get(12));
	}

}
