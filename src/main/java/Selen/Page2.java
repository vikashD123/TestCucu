package Selen;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Page2 {

	WebDriver driver;
	
	public Page2(WebDriver driver) {
		
		this.driver=driver;
	}
	
	@FindBy(how=How.CSS,using="input[placeholder='Username']")WebElement user;
	@FindBy(how=How.NAME,using="password")WebElement pass;
	@FindBy(how=How.XPATH,using="//button[@type='submit']")WebElement Login_button;
	
	public void testLoging(String userId,String passId) {
		
		user.sendKeys(userId);
		pass.sendKeys(passId);
		Login_button.click();	
	}
	
	
	
	
}
