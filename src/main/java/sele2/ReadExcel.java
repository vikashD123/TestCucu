package sele2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadExcel {

	WebDriver driver;
	
	@Test(dataProvider="crm")
	public void test(String userId,String passId) {
		
		 driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("user-name")).sendKeys(userId);
		driver.findElement(By.name("password")).sendKeys(passId);
		driver.findElement(By.cssSelector("input[value='Login']")).click();
	}
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
	}
	
	@DataProvider(name="crm")
	public Object[][]data(){
		
		Excelfile obj=new Excelfile("./Excel/testsheet.xlsx");
		
		int row=obj.rowval(1);
		
		Object[][]data=new Object[row][2];
		
		for(int i=0;i<row;i++) {
			
			data[i][0]=obj.sheetval(1,i,0);
			data[i][1]=obj.sheetval(1,i,1);
		}
		
		return data;
	}
	
}
