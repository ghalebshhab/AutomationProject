package Day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnAllerts {
	public static void main(String []args) {
		String name,pass;
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
//		driver.get("https://katalon-demo-cura.herokuapp.com");
		  driver.navigate().to("\r\n"
		  		+ "https://demo.automationtesting.in/Alerts.html");
		  driver.findElement(By.className("btn-danger")).click();
		  String text=driver.switchTo().alert().getText();
		  System.out.print(text);
		  driver.switchTo().alert().accept();
		 
		  
		 
		
		
		
		
		
	}


}