package sele2;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataValidation extends Base{

	@Test(dataProvider="sauce")
	public void testData(String userId,String passId) {
		
		driver.findElement(By.cssSelector("#user-name")).sendKeys(userId);
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys(passId);
		driver.findElement(By.cssSelector("input[class*='btn_action']")).click();
		System.out.println(driver.getTitle());
		
	}

	
	@DataProvider(name="sauce")
	public Object[][]data(){
		
		Excel val=new Excel();
		
		int row=val.row(1);
		
		Object[][]data=new Object[row][2];
		
		for(int i=0;i<row;i++) {
			
			data[i][0]=val.sheet("sheet2",i,0);
			data[i][1]=val.sheet("sheet2",i,1);		
		}
		return data;
	}

}
