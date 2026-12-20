package Selen;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBrokenLinks {

	@Test
	public void testLink() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		List<WebElement>val=driver.findElements(By.tagName("a"));
		
		int count=val.size();
		
		System.out.println("total links-----"+count);
		
		for(int i=0;i<count;i++) {
			
			WebElement tst=val.get(i);
			
			String txt=tst.getAttribute("href");
			
			verify(txt);
		}
	}
	public static void verify(String val) {
		
		try {
		
		URL ul=new URL(val);
		
		HttpURLConnection http=(HttpURLConnection)ul.openConnection();
		http.setConnectTimeout(3000);
		http.connect();
		
		if(http.getResponseCode()==200) {
			
			System.out.println(ul+" "+http.getResponseMessage());
		}
		if(http.getResponseCode()==http.HTTP_NOT_FOUND) {
			
			System.out.println(ul+" "+http.getResponseMessage()+" "+http.HTTP_NOT_FOUND);
		}
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
}
