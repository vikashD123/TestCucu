package testngcucu;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Rent {

	@BeforeTest
	public void beforetest() {
		
		System.out.println("I will excute first at test level");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("I will excute last at test level");
	}
	
	@BeforeClass
	public void testbefore() {
		System.out.println("I will excute first in rent class");
	}
	@AfterClass
	public void testafter() {
		System.out.println("I will execute last in rent class");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("I will excute before every rent method");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("I will excute after every rent method");
	}
	
	@Test
	public void privateRent() {
		System.out.println("private rent");
	}
	@Test()
	public void publicrent() {
		System.out.println("public rent");
	}
}
