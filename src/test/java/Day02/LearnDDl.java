package Day02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearnDDl {
	public static void main(String[] args) {
		
	ChromeDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
//		driver.get("https://katalon-demo-cura.herokuapp.com");
		  driver.navigate().to("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	WebElement dropdown = driver.findElement(By.id("course"));
	Select select = new Select(dropdown);
	select.selectByIndex(2);
	
	 

}}
