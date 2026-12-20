package Selen;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FirstDatadriven {

	WebDriver driver;
	
	@Test(dataProvider="saucedemo")
	public void testdata(String userId,String passId) {
		
	    driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.id("user-name")).sendKeys(userId);
		driver.findElement(By.name("password")).sendKeys(passId);
        driver.findElement(By.id("login-button")).click();
        
        String login_page=driver.findElement(By.className("app_logo")).getText();
        
        Assert.assertEquals(login_page,"Swag Labs");
        
        System.out.println("title verified successfully");
	}
	
	@AfterMethod
	public void tearDown() throws Exception{
		
		Thread.sleep(2000);
		driver.close();
	}
	
	@DataProvider(name="saucedemo")
	public Object[]data(){
		
		Object[][]data=new Object[3][2];
		
		data[0][0]="admin";
		data[0][1]="asdfg";
		
		data[1][0]="standard_user";
		data[1][1]="secret_sauce";
		
		data[2][0]="xfy";
		data[2][1]="admin1234";
		
		return data;
	 
	}
}
