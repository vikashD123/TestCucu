package Selen;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(Selen.ValidateListn.class)
public class UtiliSeListner {

	@Test(enabled=false)
	public void testBrokenLinks() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		List<WebElement>val=driver.findElements(By.tagName("a"));
		
		int count=val.size();
		
		System.out.println("total links -----"+count);
		
		for(int i=0;i<count;i++) {
			
			WebElement tst=val.get(i);
			String text=tst.getAttribute("href");
			
			verify(text);
			
		}
		
	}
	public static void verify(String url) {
		try {
		URL ul=new URL(url);
	    HttpURLConnection http=(HttpURLConnection)ul.openConnection();
	    http.setConnectTimeout(3000);
	    http.connect();
	    
	    if(http.getResponseCode()==200) {
	    	System.out.println(url+" "+http.getResponseMessage());
	    }
	    if(http.getResponseCode()==http.HTTP_NOT_FOUND) {
	    	System.out.println(url+" "+http.getResponseMessage()+" "+http.HTTP_NOT_FOUND);
	    }
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	@Test
	public void testChromeOptions() {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions opt=new ChromeOptions();
		opt.setAcceptInsecureCerts(true);
		opt.addExtensions(new File("./Extention/vk.crx"));
		opt.setExperimentalOption("excludeSwitches",Arrays.asList("enable-automation"));
		WebDriver driver=new ChromeDriver(opt);
		driver.get("https://www.cacert.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
	}
	
}
