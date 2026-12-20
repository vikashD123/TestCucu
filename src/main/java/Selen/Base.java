package Selen;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {

	WebDriver driver;
	Prop1 obj=new Prop1();
	
	@BeforeMethod
	public void launchBrowser() {
		
		driver=new ChromeDriver();
		driver.get(obj.urlval());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
		
	}
}
