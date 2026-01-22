package Task1;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.google.errorprone.annotations.ThreadSafe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;


public class LoginTest {
	public static void main(String[] args) throws InterruptedException {
		String Facility,ApplyForHos,HealthProg,VisitDate,Comment;
		
		Random rand=new Random();
		int num=rand.nextInt(3);
		String []healths={"radio_program_medicaid","radio_program_midicare","radio_program_none"};
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
//		driver.get("https://katalon-demo-cura.herokuapp.com");
		  driver.navigate().to("https://katalon-demo-cura.herokuapp.com/profile.php#login");
		  Thread.sleep(2000);
		  
		  String name = driver.findElements(By.className("form-control")).get(0).getAttribute("value");
		  String pass=driver.findElements(By.className("form-control")).get(1).getAttribute("value");
		  driver.findElement(By.name("username")).sendKeys(name);
		  Thread.sleep(1000);
		  driver.findElement(By.id("txt-password")).sendKeys(pass);
		  Thread.sleep(1000);
		  driver.findElement(By.id("btn-login")).click();
		  Thread.sleep(1000);
		  
		  WebElement ddl=driver.findElement(By.id("combo_facility"));
		  Select select=new Select(ddl);
		  select.selectByIndex(num);
		  Thread.sleep(1000);
		  driver.findElement(By.id("chk_hospotal_readmission")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.id(healths[num])).click();
		  Thread.sleep(1000);
		  driver.findElement(By.className("glyphicon-calendar")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.id("txt_visit_date"))
	      .sendKeys("25/02/2024");
		
		  driver.findElement(By.id("txt_comment")).sendKeys("This is the first test automation task");
		  Thread.sleep(1000);
		  Facility=select.getFirstSelectedOption().getText();
		  ApplyForHos= driver.findElement(By.id("chk_hospotal_readmission")).isSelected()?"Yes":"No";
		  HealthProg= driver.findElement(By.id(healths[num])).getAttribute("value");
		  VisitDate= driver.findElement(By.id("txt_visit_date")).getAttribute("value");
		  Comment=driver.findElement(By.id("txt_comment")).getAttribute("value");

		  driver.findElement(By.id("btn-book-appointment")).click();
		  
//		  System.out.print(Facility+ApplyForHos+HealthProg+VisitDate+Comment);
		 
		  
		 Assert.assertEquals(Facility, driver.findElement(By.id("facility")).getText(),
			        "❌ Facility  is NOT reflected correctly");
		 
		  Assert.assertEquals(ApplyForHos, driver.findElement(By.id("hospital_readmission")).getText(),
			        "❌ Apply For Hospital  is NOT reflected correctly");
		  
		  Assert.assertEquals(HealthProg, driver.findElement(By.id("program")).getText(),
			        "❌ Health Program  is NOT reflected correctly");
		  
		  Assert.assertEquals(VisitDate, driver.findElement(By.id("visit_date")).getText(),
			        "❌ Visit Date  is NOT reflected correctly");
		  
		  Assert.assertEquals(Comment, driver.findElement(By.id("comment")).getText(),
			        "❌ Comment  is NOT reflected correctly");


		  
	}
}
