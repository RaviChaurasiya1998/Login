package selenium_practies;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program4_Screensize {
	public  static void main(String[]args) throws InterruptedException {
		
		ChromeDriver driver=new  ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		driver.manage().window().minimize();
		Thread.sleep(2000);;
		driver.manage().window().fullscreen();
		Thread.sleep(2000);
		driver.manage().window().setSize(new Dimension(500, 900));
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(50,200));
		
	}

}
