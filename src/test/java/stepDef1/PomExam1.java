package stepDef1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.en.*;

public class PomExam1 {
	
	WebDriver driver;
	
	Page1 obj1;
	
	
@Given("User launch Orangehrm applicacation using POM")
public void user_launch_orangehrm_applicacation_using_pom() {
  
	driver=new ChromeDriver();
	obj1=PageFactory.initElements(driver,Page1.class);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
}

@When("^User enter (.*) and (.*) using POM$")
public void user_enter_admin_and_admin1234_using_pom(String userId,String passId) {
   
	obj1.addlogindetails(userId, passId);
}

@When("click on orange hrm login option")
public void click_on_orange_hrm_login_option() {
    
	obj1.clicklogin();
}

@Then("user is navigate to orangehrm profile page")
public void user_is_navigate_to_orangehrm_profile_page() throws InterruptedException {

	WebElement homepage=driver.findElement(By.cssSelector("h6[class*='oxd-text']"));
	
	String txt=homepage.getText();
	System.out.println(txt);
	
	if(txt.equalsIgnoreCase("DashBoard")) {
		
		System.out.println("user is navigated to home page");
	}
	else {
		System.out.println("user is not navigated to home page");
	}
	
	Thread.sleep(2000);
	driver.quit();
}

}
