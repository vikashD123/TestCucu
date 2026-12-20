package stepDef1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class PlaygroudAppLogin {
	
	WebDriver driver;

	@Given("User launch playground application")
	public void user_launch_playground_application() {
        
		driver=new ChromeDriver();
		driver.get("http://uitestingplayground.com/sampleapp");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
            
	}

	@When("enters valid username and password")
	public void enters_valid_username_and_password() {
	    
		driver.findElement(By.xpath("//input[contains(@name,'UserName')]")).sendKeys("Vikash");
		driver.findElement(By.cssSelector("input[class='form-control'][name='Password']")).sendKeys("pwd");
		
	}

	@When("hit the login option")
	public void hit_the_login_option() {
		driver.findElement(By.id("login")).click();
	}

	@Then("logout option is getting displayed successfully")
	public void logout_option_is_getting_displayed_successfully() {
	   
		WebElement text=driver.findElement(By.xpath("//button[text()='Log Out']"));
		
	    if(text.isDisplayed()) {
	    	
	    	System.out.println("log out option is displayed");
	    }
	    else {
	    	System.out.println("log out option is not displayed");
	    }
	}
}
