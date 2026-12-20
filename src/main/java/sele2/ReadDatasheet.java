package sele2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadDatasheet {
	WebDriver driver;

	@Test(dataProvider="sauce")
	public void test(String userId,String passId) {
		
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input[id='user-name']")).sendKeys(userId);
		driver.findElement(By.cssSelector("input[class*=input_error][id='password']"))
		.sendKeys(passId);
		driver.findElement(By.cssSelector("#login-button")).click();
	}
	
	@AfterMethod
	public void tearDown() {
	driver.close();
	
	}
	
	@DataProvider(name="sauce")
	public Object[][]testsaucedemo() {
	
		CreateDataSheet obj=new CreateDataSheet("./Excel/testsheet.xlsx");
		int row=obj.row(1);
		Object[][]data=new Object[row][2];
		for(int i=0;i<row;i++) {
			
			data[i][0]=obj.sheet("sheet2",i, 0);
			data[i][1]=obj.sheet("sheet2",i, 1);
		}
		
		return data;
	}
}
