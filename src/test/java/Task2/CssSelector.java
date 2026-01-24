package Task2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CssSelector {
	public static void main(String []args) {
		String name,pass;
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
//		driver.get("https://katalon-demo-cura.herokuapp.com");
		  driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
		  name=driver.findElements(By.tagName("b")).get(0).getText();
		  pass=driver.findElements(By.tagName("b")).get(1).getText();
		  driver.findElement(By.cssSelector("#username")).sendKeys(name);
		  driver.findElement(By.cssSelector("#password")).sendKeys(pass);
		  driver.findElement(By.cssSelector("#submit")).click();
		  
		 
		
		
		
		
		
	}


}
