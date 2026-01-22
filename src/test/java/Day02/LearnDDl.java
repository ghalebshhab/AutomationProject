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
		  
		  //Single DDL Selection
//	WebElement dropdown = driver.findElement(By.id("course"));
//	Select select = new Select(dropdown);
//	select.deselectByValue("Eclipse");
//  select.selectByIndex(1);
//  select.selectByIndex(0);
//	select.selectByContainsVisibleText("Java");
		  
		  //MultiDDL Selection
	WebElement dropdownMulti = driver.findElement(By.id("ide"));
	Select Multiselect = new Select(dropdownMulti);
	Multiselect.selectByIndex(2);
	Multiselect.selectByIndex(3);
	
	
	 

}}
