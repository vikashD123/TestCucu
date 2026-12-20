package Selen;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Page1 {

	WebDriver driver;
	
	public Page1(WebDriver driver) {
		
		this.driver=driver;
	}
	
	@FindBy(how=How.NAME,using="username")WebElement user;
	@FindBy(how=How.XPATH,using="//input[@type='password']")WebElement pass;
	@FindBy(how=How.CSS,using="button[type='submit']")WebElement login;
	
	
	public void logincrm(String userid,String passId) {
		
		user.sendKeys(userid);
		pass.sendKeys(passId);
		login.click();
		
	}
	
	
}
