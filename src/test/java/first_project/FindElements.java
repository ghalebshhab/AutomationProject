package first_project;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FindElements {
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
//		String element=driver.findElement(By.name("coverSlide")).getText();
		driver.findElement(By.id("prob")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("over")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("diag")).click();
		Thread.sleep(2000);
		driver.quit();
	
	
	
	}

}
