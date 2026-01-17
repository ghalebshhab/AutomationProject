package first_project;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetPageSource {
public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
		String Source=driver.getPageSource();
		System.out.print(Source);
		driver.quit();
		
}

}
