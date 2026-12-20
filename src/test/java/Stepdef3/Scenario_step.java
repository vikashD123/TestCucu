package Stepdef3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class Scenario_step {

	WebDriver driver;
	
	
	@Given("User is on orangehrm login page")
	public void user_is_on_orangehrm_login_page() {
		
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@When("user type userId and passId")
	public void user_type_user_id_and_pass_id() {
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		
	}

	@When("hits the login button option")
	public void hits_the_login_button_option() {
		driver.findElement(By.cssSelector("button[type='submit']")).click();
	}

	@Then("user is navigated to home page of user")
	public void user_is_navigated_to_home_page_of_user() {
		
	WebElement val=driver.findElement(By.cssSelector("h6[class^='oxd-text']"));
	
	if(val.isDisplayed()) {
		
		System.out.println("user navigated to home page");
	}
	else {
		System.out.println("user is not navigated to home page");
	}
		
	driver.quit();
	}
}
