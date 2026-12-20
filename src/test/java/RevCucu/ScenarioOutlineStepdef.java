package RevCucu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class ScenarioOutlineStepdef {

WebDriver driver;

	
@Given("User is on opensauce application")
public void user_is_on_opensauce_application() {
  
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
}

@When("^User add credentials (.*) and (.*)$")
public void user_add_credentials_vikas_and_admon(String userId,String passId) {
	
	driver.findElement(By.name("username")).sendKeys(userId);
	driver.findElement(By.cssSelector("input[type='password']")).sendKeys(passId);
	driver.findElement(By.cssSelector("button[type='submit']")).click();
}

@And("hits login button")
public void hits_login_button() {
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	
}
@Then("user is moved to profile page of opensauce")
public void user_is_moved_to_profile_page_of_opensauce() {
    
	WebElement val=driver.findElement(By.xpath("//img[@alt='client brand banner']"));
	
	String text=val.getText();
	System.out.println(text);
	driver.quit();
}

}
