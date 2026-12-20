package Stepdef3;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class Background_Stepdefi {
	
	WebDriver driver;
	
	String profile;
	

	@Given("user is on orange-hrm login page")
	public void user_is_on_orange_hrm_login_page() {
	  
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	}

	@When("user add userId and passwords details")
	public void user_add_user_id_and_passwords_details() {
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("admin123");   
	}

	@And("hit the login button")
	public void hit_the_login_button() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}


	@Given("user see profile dropdown")
	public void user_see_profile_dropdown() {
	 
		profile=driver.findElement(By.xpath("//img[@alt='profile picture']")).getAttribute("src");
		
		
		
	}

	@Then("user is navigated to home page successfully")
	public void user_is_navigated_to_home_page_successfully() {
	    
		Assert.assertTrue(profile.contains("empNumber"));
		System.out.println("user is navigated to home page successfully");
		
	}

	@When("user click on profile dropdown")
	public void user_click_on_profile_dropdown() {
	 
		driver.findElement(By.xpath("//img[@alt='profile picture']")).click();
		
		List<WebElement>drp=driver.findElements(By.xpath("//ul[@role='menu']//li/a"));
		
		for(int i=0;i<drp.size();i++) {
			
			WebElement tst=drp.get(i);
			String text=tst.getText();
			System.out.println(text);
			if(text.contains("Logout")){
				
				tst.click();
				break;
			}
		}
	}

	@Then("user should be move login page successfully")
	public void user_should_be_move_login_page_successfully() {
	   
		WebElement val=driver.findElement(By.xpath("//label[text()='Username']"));
		
		if(val.isDisplayed()) {
			System.out.println("user is navigated to login page");
		}
		else {
			System.out.println("user is not navigated to login page");
		}
	}


}
