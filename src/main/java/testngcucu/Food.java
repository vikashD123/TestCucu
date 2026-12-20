package testngcucu;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Food {

	@BeforeSuite
	public void beforesuite() {
		System.out.println("I will excute first at suite level");
	}
	
	@AfterSuite
	public void aftersuite() {
		
		System.out.println("I will excute last at suite level");
	}
	
	@Test
	public void indianfood() {
		System.out.println("indian food");
	}
	@Test
	public void frenchfood() {
		System.out.println("french food");
	}
	@Test
	public void british() {
		System.out.println("british food");
	}
}
