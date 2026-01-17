package first_project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.github.dockerjava.api.command.GraphDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenBrave {
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		WebDriver driver=new ChromeDriver(options);
		driver.get("file:///C://Graduation Project//Dashboard//index.html");
//		driver.quit();
	
	}

}
