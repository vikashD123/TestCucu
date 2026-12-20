package testngcucu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parametertest {

	@Parameters({"URL","user","pass"})
	@Test
	public void testloginorange(String urlval,String user,String pass) {
		
		WebDriver driver=new ChromeDriver();
		driver.get(urlval);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("img[alt^='profile picture'][class='oxd-userdropdown-img']")));
		
		System.out.println(driver.getTitle());
	}
}
