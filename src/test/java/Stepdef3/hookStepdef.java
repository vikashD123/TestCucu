package Stepdef3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

public class hookStepdef {

	WebDriver driver;
	
@Before("@Smoke")
public void launchBrowser() {
	
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}
	
@After("@Smoke")
public void tear_Down() throws Exception{
	
	Thread.sleep(3000);
	driver.quit();
}

@Given("User is utiapp login page")
public void user_is_utiapp_login_page() {
	
	driver.get("http://uitestingplayground.com/sampleapp");
	
}

@When("^User enter (.*) and (.*)$")
public void user_enter_user_id_and_password(String userId,String passId) {
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys(userId);
	driver.findElement(By.name("Password")).sendKeys(passId);
}

@When("hits the user login button")
public void hits_the_user_login_button() {
	
	driver.findElement(By.id("login")).click();
}

@Then("user gets the logout option")
public void user_gets_the_logout_option() {
	
	WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(50));
	
	WebElement val=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Log Out']")));
	
	if(val.isDisplayed()) {
		
		System.out.println("user is logged in successfully");
	}
	else {
		System.out.println("invalid credentials");
	}
}
	
}
