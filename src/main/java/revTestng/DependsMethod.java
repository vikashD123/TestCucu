package revTestng;

import org.testng.annotations.Test;

public class DependsMethod {

	@Test
	public void Car() {
		
		System.out.println("car testing");
	}
	@Test(dependsOnMethods={"Car"})
	public void Bike() {
		System.out.println("bike testing");
		
	}
	@Test
	public void Home() {
		
		System.out.println("Home testing");
	}
}
