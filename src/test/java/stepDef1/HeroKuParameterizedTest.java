package stepDef1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class HeroKuParameterizedTest {

WebDriver driver=null;
	
@Given("User launch Heroku app")
public void user_launch_heroku_app() {
    
	driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}

@When("^User add heroku app login (.*) and (.*)$")
public void user_name_and_password(String userId,String passId) {
    
	driver.findElement(By.id("username")).sendKeys(userId);
	driver.findElement(By.name("password")).sendKeys(passId);
}

@When("clicks on heroku app login button")
public void clicks_on_heroku_app_login_button() {
	
	driver.findElement(By.className("radius")).click();
}

@Then("user gets into secure area for valid credentilas")
public void user_gets_into_secure_area_for_valid_credentilas() {
   
	
	String text=driver.findElement(By.cssSelector("div[class='flash success']")).getText();
	
	System.out.println(text);
	
	Assert.assertTrue(text.contains("You logged"));
	
	
	
}
}
