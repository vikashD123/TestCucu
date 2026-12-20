package Stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Googlesearch {

WebDriver driver;
	
@Given("user is on google page")
public void user_is_on_google_page() {
   
	WebDriverManager.chromedriver().setup();
	
	driver=new ChromeDriver();
	
	driver.get("https://www.google.com/");
	
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	
}

@When("user add value to search option")
public void user_add_value_to_search_option() {
   
	
	driver.findElement(By.name("q")).sendKeys("selena gomez");
	
	
}

@And("hit search option")
public void hit_search_option() {
    
	driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	
}

@Then("user is navigated to search reasult")
public void user_is_navigated_to_search_reasult() {
   
	String pagesource=driver.getPageSource();
	
	Assert.assertTrue(pagesource.contains("selena gomez"));
	
	System.out.println("test passed");
	
}

	
}
