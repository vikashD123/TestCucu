package revTestng;


import org.testng.annotations.Test;

public class Loan {
	

	
	@Test(groups={"smoke"})
	public void MobileLoan() {
		System.out.println("mobile loan");
	}
	@Test
	public void CarLoan() {
		System.out.println("Car Loan");
	}
	@Test
	public void HomeLoan() {
		System.out.println("Home Loan");
	}
	
}
