package stepDef1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class PomPage {

	WebDriver driver;
	
	public PomPage(WebDriver driver) {
		
		this.driver=driver;
	}
	
	@FindBy(how=How.NAME,using="username")WebElement user;
	
	@FindBy(how=How.CSS,using="input[type='password']")WebElement pass;
	
	@FindBy(how=How.XPATH,using="//button[@type='submit']")WebElement loginicon;
	
	public void orangeLogin(String userId,String passId) {
		
		user.sendKeys(userId);
		pass.sendKeys(passId);
		
	}
	
	public void login_button() {
		
		loginicon.click();
	}
}
