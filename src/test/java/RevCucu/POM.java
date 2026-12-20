package RevCucu;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class POM {

	WebDriver driver;
	
	public POM(WebDriver driver) {
		this.driver=driver;
	}
	
	@FindBy(how=How.ID,using="user-name")WebElement userId;
	
	@FindBy(how=How.NAME,using="password")WebElement passId;
	
	@FindBy(how=How.XPATH,using="//input[@id='login-button']")WebElement log_button;
	
	@FindBy(how=How.CSS,using=".app_logo")WebElement app_log;
	
	public void loginsauce(String user,String pass) {
		
		userId.sendKeys(user);
		passId.sendKeys(pass);
	}
	
	public void click_button() {
		
		log_button.click();
	}
	
	
}
