package selenium_practies;

import org.openqa.selenium.chrome.ChromeDriver;

public class Program_1_selenium {
	public static void main(String[]args) {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		System.out.println("Title of the web page is :	"+driver.getTitle());
		System.out.println("Title of the current Page : "+driver.getCurrentUrl());
		
	
		
	}



}


