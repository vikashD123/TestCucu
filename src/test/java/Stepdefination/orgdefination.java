package Stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class orgdefination {
	
	WebDriver driver;

	@Given("user is on login page")
	public void user_is_on_login_page() {
	    
		WebDriverManager.chromedriver().setup();
		
		driver =new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
	   
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("admin123");
		
	}

	@And("click on login button")
	public void click_on_login_button() {
	    driver.findElement(By.xpath("//button[contains(@class,'orangehrm-login-button')]")).click();
	}

	@Then("user is navigated to home page")
	public void user_is_navigated_to_home_page() {
	   
		String title=driver.getTitle();
		
		System.out.println(title);
	}

	
}
