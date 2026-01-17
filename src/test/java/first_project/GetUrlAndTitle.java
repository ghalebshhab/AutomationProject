package first_project;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetUrlAndTitle {
public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
		String Url=driver.getCurrentUrl();
		System.out.println("The Current Url : "+Url);
		String title=driver.getTitle();
		System.out.println("The Current Title : "+title);
		driver.quit();

}

}
