package Stepdef3;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;

public class Backgroundorangehrm {

	WebDriver driver;
	

@Given("user is on orangehrm application login page")
public void user_is_on_orangehrm_application_login_page() {
	
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
}

@When("user enter user and pass")
public void user_enter_user_and_pass() {
	
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	
}

@When("hit enter then user is navigated to homepage")
public void hit_enter_then_user_is_navigated_to_homepage() {
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
}

@Given("user is able to see profile dropdown")
public void user_is_able_to_see_profile_dropdown() {
	
	WebElement val=driver.findElement(By.xpath("//li[@class='oxd-userdropdown']"));
	
	if(val.isDisplayed()) {
		System.out.println("user is navigated to home page");
		
	}
	else {
		System.out.println("user is not navigated to home page");
	}
}

@When("user click drop down")
public void user_click_drop_down() {
	
	driver.findElement(By.xpath("//li[@class='oxd-userdropdown']")).click();
}

@Then("logout option is available")
public void logout_option_is_available() {
	
   List<WebElement>val=driver.findElements(By.xpath("//ul[@class='oxd-dropdown-menu']//li/a"));
   
     for(int i=0;i<val.size();i++) {
    	 
    	 WebElement drp=val.get(i);
    	 
    	 String text=drp.getText();
    	 
    	 if(text.equalsIgnoreCase("Logout")) {
    		 
    		 System.out.println("logout option is available");
    	 }
    	 else {
    		 System.out.println("logout option is not available");
    	 }
     }
}

@Given("when user click logout option from dropdown")
public void when_user_click_logout_option_from_dropdown() {
	
	driver.findElement(By.xpath("//li[@class='oxd-userdropdown']")).click();
	
	WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement val=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Logout']")));
	
	val.click();
}

@Then("user is navigated to login page of orange hrm page")
public void user_is_navigated_to_login_page_of_orange_hrm_page() {
	
	WebElement logo=driver.findElement(By.xpath("//label[text()='Username']"));
	
	if(logo.isDisplayed()) {
		System.out.println("user is navigated to home page");
	}
	else {
		System.out.println("user is not navigated to home page");
	}
}

}
