package testcases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadFile {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Properties prop 	=new Properties();
		prop.load(new FileInputStream("C:\\Users\\ravi1\\WebDriver\\src\\test\\java\\testcases\\data.properties"));
		System.out.println(prop.getProperty("url"));

	}

}
