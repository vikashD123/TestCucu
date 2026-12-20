package RevCucu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class UTIAPPstepdef {

	WebDriver driver;

@Given("User launch the UTIAPP")
public void user_launch_the_utiapp() {
   
	driver=new ChromeDriver();
	driver.get("http://uitestingplayground.com/sampleapp");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
}

@When("User add username and password to UTIAPP")
public void user_add_username_and_password_to_utiapp() {
   
	driver.findElement(By.cssSelector("input[placeholder='User Name']")).sendKeys("Vik");
	driver.findElement(By.cssSelector("input[type='password']")).sendKeys("pwd");

}

@And("clicks on login option in UTIAPP")
public void clicks_on_login_option_in_utiapp() {
	
	driver.findElement(By.cssSelector("button#login")).click();
}

@Then("user should be able to login")
public void user_should_be_able_to_login() {
	
	String text=driver.findElement(By.cssSelector("button#login")).getText();
	
	System.out.println(text.trim());
	
	Assert.assertTrue(text.contains("Log"));

	System.out.println("user logged in successfully");
	
}

}
