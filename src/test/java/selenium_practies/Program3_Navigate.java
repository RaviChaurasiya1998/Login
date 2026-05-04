package selenium_practies;

import org.openqa.selenium.chrome.ChromeDriver;

public class Program3_Navigate {
    public static void main(String[] args) throws InterruptedException {
  Thread.sleep(2000);
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.engineerdiaries.com/selenium");
       Thread.sleep(2000);
       driver.get("https://www.geeksforgeeks.org/");
       Thread.sleep(2000);
       driver.navigate().back();
    }
}
