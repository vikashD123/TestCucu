package testngcucu;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestBrokenLinks {

	@Test
	public void testBroken() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		List<WebElement>val=driver.findElements(By.tagName("a"));
		
		int count=val.size();
		System.out.println("total links----"+count);
		
		for(int i=0;i<count;i++) {
			WebElement tst=val.get(i);
			
			String text=tst.getAttribute("href");
			
			verify(text);
		}
	}
	public static void verify(String urltext) {
		try {
		URL ul=new URL(urltext);
		HttpURLConnection http=(HttpURLConnection)ul.openConnection();
		
		http.setConnectTimeout(3000);
		http.connect();
		
		if(http.getResponseCode()==200) {
			System.out.println(urltext+" "+http.getResponseMessage());
			
		}
		if(http.getResponseCode()==http.HTTP_NOT_FOUND) {
			
			System.out.println(urltext+" "+http.getResponseMessage()+" "+http.HTTP_NOT_FOUND);
		}
		
		
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
