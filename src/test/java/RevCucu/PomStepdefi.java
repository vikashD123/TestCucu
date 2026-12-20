package RevCucu;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class PomStepdefi {
	
	WebDriver driver;
	POM obj;

@Given("User is on saucedemo login page")
public void user_is_on_saucedemo_login_page() {
	
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	obj=PageFactory.initElements(driver,POM.class);
}

@When("^User enters (.*) and (.*) on login page$")
public void user_enters_xyz_and_on_login_page(String user,String Pass) {
    
	obj.loginsauce(user,Pass);
}

@And("clicks on login button")
public void clicks_on_login_button() {
    
	obj.click_button();
}

@Then("user is navigated to sauce demo home page")
public void user_is_navigated_to_sauce_demo_home_page() {
	
	String text=obj.app_log.getText();
	
	System.out.println(text);
	
	Assert.assertEquals(text.trim(),"Swag Labs");
	
	System.out.println("user is navigated to home page");
	
	driver.quit();
}


}
