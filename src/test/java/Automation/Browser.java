package Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 how to Lunch Browsers in webDriver 
 how to open URL?
 how to capture Title of the page 
 how to capture URL  of the page
 how to capture pasesource of the page 
 
 */

 class Browser {
	public static void main(String[]args) {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		System.out.println("Title of the web page is :	"+driver.getTitle());
		System.out.println("Title of the current Page : "+driver.getCurrentUrl());
		
	
		
	}



}
