package stepDef1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Page1 {

	WebDriver driver ;
	
	public Page1(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(how=How.NAME,using="username")WebElement userId;
	
	@FindBy(how=How.CSS,using="input[type='password']")WebElement passId;
	
	@FindBy(how=How.XPATH,using="//button[@type='submit']")WebElement login;
	
	
	public void addlogindetails(String user,String pass) {
		
	   userId.sendKeys(user);
	   passId.sendKeys(pass);
	   
	}
	public void clicklogin() {
		
		login.click();
	}
}
