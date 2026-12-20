package Stepdef3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;

public class Scenario_Outline_Step {
	
	WebDriver driver;

	@Given("user is on herokuapp login page")
	public void user_is_on_herokuapp_login_page() {
		
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}

	@When("^user enter valid (.*) and (.*)$")
	public void user_enter_valid_abbdik_and_hjk09797789(String user,String pass) {
		
		driver.findElement(By.cssSelector("#username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		
	}

	@And("click on login button option")
	public void click_on_login_button_option() {
		driver.findElement(By.className("radius")).click();
	}

	@Then("Logout option is displayed")
	public void logout_option_is_displayed() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		
		WebElement val=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon-2x icon-signout']")));
		
		if(val.isDisplayed()) {
			
			System.out.println("user logged in successfully");
			
			val.click();
		}
		else {
			System.out.println("invalid user credentials");
		}
	}



}
