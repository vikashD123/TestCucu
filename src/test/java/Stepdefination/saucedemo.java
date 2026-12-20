package Stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class saucedemo {

WebDriver driver;


@Given("user is on login page of souce demo application")
public void user_is_on_login_page_of_souce_demo_application() {

	WebDriverManager.chromedriver().setup();
	
	driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	driver.get("https://www.saucedemo.com/");
	
	
}

@When("use type valid username and valid password")
public void use_type_valid_username_and_valid_password() {
    
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	
	
}

@And("clicks on singin button")
public void clicks_on_singin_button() {
   
	driver.findElement(By.id("login-button")).click();
}

@Then("user is moved to profile page successfully")
public void user_is_moved_to_profile_page_successfully() {
   
	String text=driver.findElement(By.xpath("//div[text()='Swag Labs']")).getText();
	
	System.out.println(text);
	
	
}


	
}

