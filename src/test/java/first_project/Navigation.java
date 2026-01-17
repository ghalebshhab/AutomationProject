package first_project;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Navigation {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
	    driver.navigate().to("https://google.com");
	    driver.navigate().back();
	    driver.navigate().forward();
	    driver.navigate().refresh();
	    driver.navigate().back();
	    driver.navigate().refresh();
		
		
		
		
		
		
	} 

}
