package testngcucu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;

public class ScenarioStepdefination {

	WebDriver driver;

@Given("User is on login page for herokuapp")
public void user_is_on_login_page_for_herokuapp() {
    
	driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}

@When("User type usrname and pwd")
public void user_type_usrname_and_pwd() {
  
	driver.findElement(By.name("username")).sendKeys("tomsmith");
	driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
	
}

@When("click the login button")
public void click_the_login_button() {
 
	driver.findElement(By.cssSelector("button[type='submit']")).click();
}

@Then("User should be logged in successfully")
public void user_should_be_logged_in_successfully() {
  
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement val=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.flash")));
	
	if(val.isDisplayed()) {
		System.out.println("user is logged in successfully");
	}
	
	else {
		System.out.println("user is not logged in successfully");
	}
}
}
