package Selen;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadExcelDataProvider {

	WebDriver driver;
	
	@Test(dataProvider="sauce")
	public void testExcel(String userId,String passId) {
		
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/inventory.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    driver.findElement(By.name("user-name")).sendKeys(userId);
	    driver.findElement(By.id("password")).sendKeys(passId);
	    driver.findElement(By.xpath("//input[@value='Login']")).click();
		
	}
	
	@AfterMethod
	public void tearDown() throws Exception{
		Thread.sleep(3000);
		driver.close();
	}
	
	@DataProvider(name="sauce")
	public Object[][]loginsauce() {
		
		ExcelSheet sh=new ExcelSheet("./Excel/testsheet.xlsx");
		int row=sh.row(1);
		Object[][]data=new Object[row][2];
		for(int i=0;i<row;i++) {
			
			data[i][0]=sh.sheet("Sheet2",i,0);
			data[i][1]=sh.sheet("Sheet2",i,1);
		}
		return data;
	}
}
