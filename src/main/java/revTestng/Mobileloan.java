package revTestng;


import org.testng.annotations.Test;

public class Mobileloan {



	@Test
	public void mobileRecharge() {
		System.out.println("mobile recharge");	
	}
	@Test(groups={"smoke"})
	public void mobileCharger() {
		System.out.println("mobile charger");
	}
	@Test
	public void testmobileAdapter() {
		
		System.out.println("mobile adaptor");
	}
}
