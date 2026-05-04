package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StatusofWebElement {
	public static void main(String[]args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		WebElement serchstore =driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		System.out.println("Display Status "+serchstore.isDisplayed());//true
		System.out.println("Display Enable"+serchstore.isEnabled());//true
		//isSelected 
		
	WebElement male=	driver.findElement(By.xpath("//input[@id='gender-male']"));
	WebElement female=	driver.findElement(By.xpath("//input[@id='gender-female']"));
	//dropdown radiao buttons 
	System.out.println(male.isSelected());//false 
	System.out.println(female.isSelected());//false
	male.click();
	System.out.println(male.isSelected());//true
	System.out.println(female.isSelected());//false 
	female.click();
	System.out.println(male.isSelected());//true
	System.out.println(female.isSelected());//false
		
		
		
	}

}
