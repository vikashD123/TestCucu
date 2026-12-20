package testngcucu;

import org.testng.annotations.Test;

public class Loans {

	@Test(dependsOnMethods={"homeLoan"})
	public void CarLoan() {
		
		System.out.println("car loan");
	}
	
	@Test
	public void homeLoan() {
		System.out.println("home loan");
	}
	@Test(timeOut=4000)
	public void Mobileloan() {
		System.out.println("mobile loan");
	}
	@Test
	public void MobileSimLoan() {
		
		System.out.println("mobile sim loan");
	}
}

