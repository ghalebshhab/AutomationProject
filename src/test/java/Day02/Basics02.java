package Day02;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basics02 {
public static void main(String[] args) {
	
	WebDriverManager.chromedriver().setup();
	ChromeDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
//	driver.get("https://katalon-demo-cura.herokuapp.com");
	  driver.navigate().to("https://katalon-demo-cura.herokuapp.com/profile.php#login");
	  String name = driver.findElements(By.className("form-control")).get(0).getAttribute("value");
	  String pass=driver.findElements(By.className("form-control")).get(1).getAttribute("value");
	  driver.findElement(By.name("username")).sendKeys(name);
	  driver.findElement(By.id("txt-password")).sendKeys(pass);
	  driver.findElement(By.id("btn-login")).click();
//	  String maketext=driver.findElement(By.tagName("h2")).getText();
//	  System.out.println(maketext);
	  driver.findElement(By.linkText("info@katalon.com")).click();

	  
	    
	  
//	    driver.navigate().back();
//	    driver.navigate().forward();
//	    driver.navigate().refresh();
//	    driver.navigate().back();
//	    driver.navigate().refresh();
	  
}
}
