package Selen;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class UtiliseofBaseClass extends Base {

	@Test
	public void testsaucedemo() {
		
		driver.findElement(By.cssSelector("#user-name")).sendKeys("locked_out_user");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("input[class*='submit-button']")).click();
	}
	
}
