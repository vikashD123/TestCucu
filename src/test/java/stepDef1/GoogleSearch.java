package stepDef1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class GoogleSearch {
	
	WebDriver driver;

	@Given("User is on google search page")
	public void user_is_google_search_page() {
	  
		driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@When("user type valide value on search bar")
	public void user_type_valide_value_on_search_bar() {
	  driver.findElement(By.name("q")).sendKeys("Facebook.com");
		
	}

	@When("hit enter in search option")
	public void hit_enter_in_search_option() {
		
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		
		WebElement val=driver.findElement(By.xpath("//b[text()='About this page']"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.visibilityOf(val));
		
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[name='a-zcv4dufssv2l']")));
		
		driver.findElement(By.id("recaptcha-anchor")).click();
	}

	@Then("user is moved to that particular search option")
	public void user_is_moved_to_that_particular_search_option() {
	   
		String page_source=driver.getPageSource();
		
		Assert.assertTrue(page_source.contains("facebook"));
		
		driver.close();
	}


}
