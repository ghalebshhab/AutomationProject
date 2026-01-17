package first_project;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SpecificDimension {
public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
		Dimension dim=new Dimension(414,896);
		driver.manage().window().setSize(dim);
		


}
}
