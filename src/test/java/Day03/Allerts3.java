package Day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Allerts3 {
	public static void main(String []args) {
		String name,pass;
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
//		driver.get("https://katalon-demo-cura.herokuapp.com");
		  driver.navigate().to("\r\n"
		  		+ "https://demo.automationtesting.in/Alerts.html");
		  driver.findElements(By.className("analystic")).get(2).click();
		  driver.findElement(By.className("btn-info")).click();
		  driver.switchTo().alert().sendKeys("This is a thrid allert");
		  driver.switchTo().alert().accept();
		 
		  
		 
		
		
		
		
		
	}

}
