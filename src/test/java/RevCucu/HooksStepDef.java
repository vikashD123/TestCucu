package RevCucu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

public class HooksStepDef {

WebDriver driver;

	
@Before("@Smoke")
public void launchBrowser() {
	
	driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}

@After("@Smoke")
public void close_Browser() {
	
	driver.quit();
}
	

@Given("user is on sauce demo login app")
public void user_is_on_sauce_demo_login_app() {
	
	driver.get("https://www.saucedemo.com/");
}

@When("^user put (.*) and (.*) at login page$")
public void user_put_srtui_and_kjkjg1234_at_login_page(String user,String pass) {
	
	driver.findElement(By.id("user-name")).sendKeys(user);
	driver.findElement(By.name("password")).sendKeys(pass);
}

@When("clicks the login_button")
public void clicks_the_login_button() {
	driver.findElement(By.id("login-button")).click();
}

@Then("User is moved to swag labs page")
public void user_is_moved_to_swag_labs_page() {
	
	WebElement val=driver.findElement(By.cssSelector(".app_logo"));
	
	System.out.println(val.getText());
	
	if(val.isDisplayed()) {
		
		System.out.println("user is navigated to home page");
		
		driver.quit();
	}
	else {
		System.out.println("user doesn't have valid credentials");
	}
	
}



}
