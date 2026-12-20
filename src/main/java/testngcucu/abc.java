package testngcucu;

import org.testng.annotations.Test;

public class abc {

	@Test
	public void testPali() {
		
		int no=121;
		int temp=no;
		int rem;
		int rev=0;
		
		while(temp!=0) {
			
			rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		if(no==rev) {
			System.out.println("no is pali");
		}
		else {
			System.out.println("no is not pali");
		}
	}
}
