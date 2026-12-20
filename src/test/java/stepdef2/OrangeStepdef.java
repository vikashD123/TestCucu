package stepdef2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.*;

public class OrangeStepdef {
	
	WebDriver driver;

@Before("@Orange")
public void launch_browser() {
	System.out.println("I will launch browser");
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
}
@BeforeStep("@Orange")
public void testbefore() {
	System.out.println("I will before every step");
}
@AfterStep("@Orange")
public void testafter() {
	System.out.println("I will run after every step");
}
	
	
@Given("User is on Login page of OrangeHRM application")
public void user_is_on_login_page_of_orange_hrm_application() {
	
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
}

@When("^User add valid (.*) and (.*) to the application$")
public void user_adduserdetails_to_the_application(String user,String pass) {
	
	driver.findElement(By.name("username")).sendKeys(user);
	driver.findElement(By.name("password")).sendKeys(pass);
	
}

@And("hit the login option to the application")
public void hit_the_login_option_to_the_application() {
	
	driver.findElement(By.cssSelector("button[type='submit']")).click();
}

@Then("user should be moved to home page")
public void user_should_be_moved_to_home_page() {
	
	String text =driver.findElement(By.xpath("//span[text()='PIM']")).getText();
	
	System.out.println(text);
	
	if(text.equalsIgnoreCase("PIM")) {
		
		System.out.println("user is moved to home page");
	}
	else {
		System.out.println("user is not moved to home page");
	}
}

@After("@Orange")
public void closeApp() throws Exception {
	System.out.println("I will close the browser");
	Thread.sleep(2000);
	driver.quit();
}

}
