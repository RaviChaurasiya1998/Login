package Automation;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automation_GetMethod {
	
	public static void main(String []args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com");
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		   // String windowid=  driver.getWindowHandle();
		    
		   // System.out.println("Window ID: "+windowid); //29B0C9DC6753D9D9E71D8E720EC57D45  6D21177FD3E3A47495A16B8EBABA9635
		
		
		driver.findElement(By.linkText("merrymoonmary")).click();
		//Set<String> windowids =driver.getWindowHandles();
		//System.out.println(windowids);
		Thread.sleep(5000);
		driver.close();
		
		
	}

}
