package stepDef1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.en.*;

public class OrangehrmLogin {

	WebDriver driver;
	PomPage obj;

@Given("User launch Orangehrm applicacation")
public void user_launch_orangehrm_applicacation() {
    
	driver =new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
	
	obj=PageFactory.initElements(driver,PomPage.class);
	
}

@When("^User enter valid (.*) and (.*)$")
public void user_enter_valid_use_id_and_pass_id(String user,String pass) {
 
	obj.orangeLogin(user, pass);
}

@And("Click on  login option in orangehrm app")
public void click_on_login_option_in_orangehrm_app() {

	obj.login_button();
}

@Then("User should be navigated to orangehrm profile page successfully")
public void user_should_be_navigated_to_orangehrm_profile_page_successfully() {


	WebElement val=driver.findElement(By.xpath("//h6[contains(@class,'oxd-text')]"));
	
	String txt=val.getText();
	
	System.out.println(txt);

}

}
