package sele2;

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
import org.testng.annotations.Test;

public class Sele2 {

	@Test(enabled=false)
	public void testbrokenLinks() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		List<WebElement>val=driver.findElements(By.tagName("a"));
		
		int count=val.size();
		
		System.out.println("total links---"+count);
		
		for(int i=0;i<count;i++) {
			
			WebElement tst=val.get(i);
			
			String txt=tst.getAttribute("href");
			verify(txt);
		}
	}
	public static void verify(String val) {
		try {
		URL ul=new URL(val);
		HttpURLConnection http= (HttpURLConnection)ul.openConnection();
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
	@Test(enabled=false)
	public void testchromeoption() {
		
		ChromeOptions opt=new ChromeOptions();
		opt.addExtensions(new File("./Extention/vk.crx"));
		opt.setAcceptInsecureCerts(true);
		opt.setExperimentalOption("excludeSwitches",Arrays.asList("enable-automation"));
		
		WebDriver driver=new ChromeDriver(opt);
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void testUtilityConfig1() {
		
		Utilityconfig1 obj=new  Utilityconfig1();
		WebDriver driver=new ChromeDriver();
		driver.get(obj.url());
		driver.manage().window().maximize();
	}
	
}
