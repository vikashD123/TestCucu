package sele2;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestBaseClass extends Base{

	
	@Test
	public void launch() {
		
		driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("input[class^='input_error'][id='password']"))
		.sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
}
