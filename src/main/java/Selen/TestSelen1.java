package Selen;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.joda.time.LocalDate;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;



import io.github.bonigarcia.wdm.WebDriverManager;

public class TestSelen1 {

	@Test(enabled=false)
	public void testCheckRadio() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		List<WebElement>val=driver.findElements(By.xpath("//input[@type='radio'and @name='lang']"));
		
		int count=val.size();
		
		System.out.println("total radio button-----"+count);
		
		for(int i=0;i<count;i++) {
			
			WebElement radio=val.get(i);
			
			String text=radio.getAttribute("id");
			System.out.println(text);
			
			if(text.equalsIgnoreCase("C#")) {
				
				radio.click();
				break;
			}
		}
	
		Thread.sleep(2000);
		driver.close();
	}
	@Test(enabled=false)
	public void testcheckkBox() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html");
		
		List<WebElement>val=driver.findElements(By.xpath("//input[@type='checkbox'and @name='lang']"));
		
		System.out.println("checkbox-----"+val.size());
		
		for(int i=0;i<val.size();i++) {
			
			WebElement check=val.get(i);
			
			String text=check.getAttribute("id");
			
			System.out.println(text);
			
			if(text.equalsIgnoreCase("sing")) {
				
				check.click();
			}
			if(text.equalsIgnoreCase("code")) {
				
				check.click();
			}
			
		}
		Thread.sleep(2000);
		driver.close();
	}
	@Test(enabled=false)
	public void dropdownbyselect() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/select-menu");
		
		WebElement val=driver.findElement(By.id("oldSelectMenu"));
		Select drp=new Select(val);
		System.out.println("before selecting---"+drp.getFirstSelectedOption().getText());
		drp.selectByIndex(2);
		System.out.println("after selecting by index---"+drp.getFirstSelectedOption().getText());
		drp.selectByValue("7");
		System.out.println("after selecting by value---"+drp.getFirstSelectedOption().getText());
		drp.selectByVisibleText("Aqua");
		System.out.println("after selecting by visibletext---"+drp.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		driver.close();
	}
	@Test(enabled=false)
	public void testselectAllvalue() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/select-menu");
		
		WebElement tst=driver.findElement(By.id("oldSelectMenu"));
		
		Select val=new Select(tst);
		
		List<WebElement>list=val.getOptions();
		
		System.out.println("total val---"+list.size());
		
		for(int i=0;i<list.size();i++) {
			
			WebElement drp=list.get(i);
			
			String txt_val=drp.getText();
			System.out.println(txt_val);
			
			if(txt_val.equalsIgnoreCase("Indigo")) {
				
				drp.click();
				break;
				
			}
		}
	}
	@Test(enabled=false)
	public void testBootStrap() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html#");
		
		driver.findElement(By.cssSelector("#menu1")).click();
		
		List<WebElement>val=driver.findElements(By.xpath("//ul[@class='dropdown-menu']//li/a"));
		
		int count=val.size();
		
		System.out.println("total val in the drp----"+count);
		
		for(int i=0;i<count;i++) {
			
			WebElement tst=val.get(i);
			
			String txt=tst.getText();
			
			System.out.println(txt);
			
			if(txt.equalsIgnoreCase("JavaScript")) {
				
				tst.click();
				
				break;
			}
		}
		
		String title= driver.getTitle();
		
		System.out.println(title);
		
		Assert.assertEquals(title,"Automation - Selenium WebDriver tutorial Step by Step");
	}
	
	@Test(enabled=false)
	public void testErrorMessage() throws IOException {
	
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
		driver.findElement(By.cssSelector("button[name='signin']")).click();
		String error_message=driver.findElement(By.id("username-error")).getText();
		System.out.println(error_message);
		Assert.assertTrue(error_message.contains("This is required"));
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("./Screen/yahoo.png"));
		
	}
	@Test(enabled=false)
	public void testAlert() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://ksrtc.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(By.id("submitSearch")))
		.click().build().perform();
		
		Alert alt=driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.accept();
		UtilityScreen.capture(driver,"KSRCTCpop");
			
	}
	
	@Test(enabled=false)
	public void testframe() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("file:///C:/Users/Vikas/OneDrive/Desktop/vk.html");
		driver.switchTo().frame("w3c");
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//button[text()='Automation Tools']"))).perform();
		
		List<WebElement>tst=driver.findElements(By.xpath("//div[@class='dropdown-content']//a"));
		
	    int count=tst.size();
	    System.out.println("total val----"+count);
	    
	    for(int i=0;i<count;i++) {
	    	
	    	WebElement val=tst.get(i);
	    	
	    	String val_drp=val.getText();
	    	
	    	System.out.println(val_drp);
	    }
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.partialLinkText("Click here")).click();
		
		System.out.println(driver.getTitle());
	}

@Test(enabled=false)
public void testMultpleWindow1() {
	
	WebDriverManager.chromedriver().setup();
	
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://seleniumpractise.blogspot.com/2017/07/multiple-window-examples.html");
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	String parent =driver.getWindowHandle();
	
	System.out.println("parent window id===="+parent);
	
	driver.findElement(By.cssSelector("a[href='//www.google.com']")).click();
	
	Set<String>handle=driver.getWindowHandles();
	
	for(String child:handle) {
		
		if(!parent.equals(child)) {
			
			driver.switchTo().window(child);
			
			System.out.println("child window id----"+child);
			
			System.out.println("child page title---"+driver.getTitle());
			
			driver.close();
		}
	}
	driver.switchTo().window(parent);
	
	System.out.println("parent page title-----"+driver.getTitle());
	driver.quit();
}
	
@Test(enabled=false)
public void testbootStapLogin1() {
WebDriverManager.chromedriver().setup();
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://seleniumpractise.blogspot.com/2016/11/handle-bootstrap-model-dialog-in.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	driver.findElement(By.xpath("//button[text()='Click here to Login']")).click();
	
	driver.findElement(By.xpath("//input[@type='text'][1]")).sendKeys("vikash");
	
	driver.findElement(By.xpath("//button[text()='Close']")).click();
}
@Test(enabled=false)
public void testbootstapGoibo() {
    WebDriver driver=new ChromeDriver();
	driver.get("https://www.goibibo.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.findElement(By.className("loginCont__input")).sendKeys("899879879");
	driver.findElement(By.xpath("//span[@role='presentation']")).click();
}
@Test(enabled=false)
public void testExplicatSWait() {
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.manage().window().maximize();
	
	driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
	
	driver.findElement(By.xpath("//button[text()='Click me to start timer']")).click();
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement val=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='QTP']")));
	
	if(val.isDisplayed()) {
		
		System.out.println("val is displayed");
	}
	else {
		System.out.println("val is not displayed");
	}
}
@Test(enabled=false)
public void testRightClick() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://swisnl.github.io/jQuery-contextMenu/demo/accesskeys.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebElement right=driver.findElement(By.xpath("//span[text()='right click me']"));
	Actions act=new Actions(driver);
	act.contextClick(right).perform();
	List<WebElement>val=driver.findElements(By.xpath("//ul[contains(@class,'context-menu-list')]//li/span"));
	for(int i=0;i<val.size();i++) {
		WebElement tst=val.get(i);
		
		String text=tst.getText();
		System.out.println(text);
		
		if(text.contains("C")) {
			
			tst.click();
			break;
		}
		
	}
	String text=driver.switchTo().alert().getText();
	System.out.println("alert text----"+text);
	
	driver.switchTo().alert().accept();
}
@Test(enabled=false)
public void testdoubleClick() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://api.jquery.com/dblclick/");
	
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe")));
	
	Actions act=new Actions(driver);
	act.moveToElement(driver.findElement(By.xpath("//span[text()='Double click the block']//preceding-sibling::div")))
	.doubleClick().build().perform();		
}
@Test(enabled=false)
public void testdragandrop() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://jqueryui.com/droppable/");
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe")));
	WebElement src=driver.findElement(By.id("draggable"));
	WebElement tgt=driver.findElement(By.id("droppable"));
	
	Actions act=new Actions(driver);
	act.dragAndDrop(src, tgt).perform();
	
}
@Test(enabled=false)
public void testkeyboard() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/key_presses?");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.findElement(By.cssSelector("#target")).sendKeys("N");
	WebElement val=driver.findElement(By.id("result"));
	System.out.println(val.getText());
	Assert.assertTrue(val.getText().contains("N"));
	
	System.out.println("you have pressed key");
	
	driver.findElement(By.cssSelector("#target")).sendKeys(Keys.BACK_SPACE);
	
	WebElement val2=driver.findElement(By.cssSelector("#result"));
	
	System.out.println(val2.getText());
	
	if(val2.isDisplayed()) {
		
		System.out.println("BACK_SPACE was pressed");
	}
	else {
		System.out.println("BACK_SPACE was not pressed");
	}
}
@Test(enabled=false)
public void testDragable() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://jqueryui.com/draggable/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	WebElement src=driver.findElement(By.id("draggable"));
	
	Actions act=new Actions(driver);
	
	act.dragAndDropBy(src,200,-150).perform();
	
}

@Test(enabled=false)
public void testMousehover() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-perform-mouse-hover-in-selenium.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	Actions act=new Actions(driver);
	act.moveToElement(driver.findElement(By.className("dropbtn"))).perform();
	
	List<WebElement>val=driver.findElements(By.xpath("//div[@class='dropdown-content']//a"));
	
	for(int i=0;i<val.size();i++) {
		
		WebElement tst=val.get(i);
		
		String txt=tst.getText();
		
		System.out.println(txt);
		
		if(txt.equalsIgnoreCase("Appium")) {
			
			tst.click();
			break;
		}
	}
	
	System.out.println(driver.getTitle());
	
	Assert.assertTrue(driver.getTitle().contains("Appium"));
	
	System.out.println("title page verified");
	
	Util.screen(driver,"appium");
	
}

@Test(enabled=false)
public void testBrokenLink() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-perform-mouse-hover-in-selenium.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	List<WebElement>val=driver.findElements(By.tagName("a"));
	
	int count=val.size();
	System.out.println(count);
	
	for(int i=0;i<count;i++) {
		
		WebElement tst=val.get(i);
		
		String txt=tst.getAttribute("href");
		
		verifyURL(txt);
	}
}
	public static void verifyURL(String url) {
		try {
		URL ul=new URL(url);
		
		HttpsURLConnection httpurl=(HttpsURLConnection)ul.openConnection();
		httpurl.setConnectTimeout(3000);
		httpurl.connect();
		
		if(httpurl.getResponseCode()==200) {
			
			System.out.println(url+" "+httpurl.getResponseMessage());
		}
		
		if(httpurl.getResponseCode()==httpurl.HTTP_NOT_FOUND) {
			System.out.println(url+" "+httpurl.getResponseMessage()+" "+httpurl.HTTP_NOT_FOUND);
		}
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
}
	@Test(enabled=false)
	public void testJavascip1() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement editbox=driver.findElement(By.id("username"));
		
		WebElement checkbox=driver.findElement(By.id("persistent"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].value='vikash'",editbox);
		
		js.executeScript("arguments[0].click()",checkbox);
		
		js.executeScript("scrollBy(0,300)");
		
		
	}
	@Test(enabled=false)
	public void testscrollIntoView() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement val=driver.findElement(By.xpath("//div[@id='mCSB_4']//p[4]"));	
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",val);
		System.out.println(val.getText());
		Takes.screen(driver,"custom-scrollbar");
	}
	@Test(enabled=false)
	public void testelemtnotclickable() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement val=driver.findElement(By.id("persistent"));
		
		if(val.isSelected()) {
			
			driver.findElement(By.id("persistent")).click();
		}
		else {
			System.out.println("check box was  not checked");
		}
	}
	@Test(enabled=false)
	public void testhiddenelement() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		List<WebElement>val=driver.findElements(By.xpath("//input[@id='male']"));
		
		for(int i=0;i<val.size();i++) {
			
			WebElement tst=val.get(i);
			int x=tst.getLocation().getX();
			
			if(x!=0) {
				
				tst.click();
				break;
				
			}
		}
	}
	@Test(enabled=false)
	public void testChriomeOptions() {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions opt=new ChromeOptions();
		opt.addExtensions(new File("./Extention/vk.crx"));
		opt.setAcceptInsecureCerts(true);
		opt.setExperimentalOption("excludeSwitches",Arrays.asList("enable-automation"));
		
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.cacert.org/");
		
	}

   @Test(enabled=false)
   public void testCalender() {
	   
	   WebDriverManager.chromedriver().setup();
	   ChromeOptions opt=new ChromeOptions();
	   opt.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking","enable-automation"));
	   WebDriver driver=new ChromeDriver(opt);
	   driver.get("https://www.goibibo.com/");
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	   driver.findElement(By.xpath("//span[@role='presentation']")).click();
	   
	   driver.findElement(By.id("fromCity")).click();
	   
	   driver.findElement(By.xpath("//input[@type='text' and @placeholder='From']")).sendKeys("Bangalore");
	   ////div[contains(@class,'autoSuggestPlugin')]//following-sibling::div//li
	   
	   List<WebElement>val=driver.findElements(By.xpath("//div[contains(@class,'autoSuggestPlugin')]//following-sibling::div//li"));
	   
	   for(int i=0;i<val.size();i++) {
		   
		   WebElement tst=val.get(i);
		   String txt=tst.getText();
		   System.out.println(txt);
		   if(txt.contains("Bengaluru")) {
			   
			   tst.click();
			   break;
		   }
	   }
	   
	   
	   driver.findElement(By.id("toCity")).click();
	   
	   driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("Patna");
	   
	   List<WebElement>tocity=driver.findElements(By.xpath("//div[@role='listbox']//ul/li//span")); 
	   for(int i=0;i<tocity.size();i++) {   
		   WebElement tst=tocity.get(i);
		   String txt=tst.getText();
		   System.out.println(txt);
		   if(txt.contains("Patna")) {
			   
			   tst.click();
			   break;
		   }
	   }
	   
	  List<WebElement>start_date= driver.findElements(By.xpath("(//div[@class='DayPicker-Month'])[1]//p[1]"));
	  
	  LocalDate dt=LocalDate.now();
	  
	  int time=dt.getDayOfMonth();
	  
	  String current=String.valueOf(time);
	  
	  for(int i=0;i<start_date.size();i++) {
		  
		  WebElement tst=start_date.get(i);
		  
		  String txt=tst.getText();
		  System.out.println(txt);
		  
		  if(txt.equalsIgnoreCase(current)) {
			  tst.click();
			  break;
		  }
	  } 
   }
   @Test(enabled=false)
   public void testCal1() {
	   
	   WebDriverManager.chromedriver().setup();
	   WebDriver driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   driver.get("https://www.redbus.in/");
	   driver.findElement(By.xpath("//div[@aria-label='Select date of journey']")).click();
	   LocalDate dt=LocalDate.now().plusDays(1);
	   int ds=dt.getDayOfMonth();
	   String txt=String.valueOf(ds);
	   System.out.println(txt);
	   
	   List<WebElement>val=driver.findElements(By.xpath("//div[@class='mainDatesWrap___56bc92']//ul//li"));
	   
	   for(int i=0;i<val.size();i++) {
		   
		   WebElement tst=val.get(i);
		   
		   String data=tst.getText();
		   
		   if(data.equalsIgnoreCase(txt)) {
			   
			   tst.click();
			   break;
		   }
		   
	   }
	   
	      
   }
  
   @Test(enabled=false)
   public void testDynamicwebtable() {
	   
	   WebDriverManager.chromedriver().setup();
	   
	   WebDriver driver=new ChromeDriver();
	   
	   driver.manage().window().maximize();
	   
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	   driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
	   
	   //table header
	   List<WebElement>val=driver.findElements(By.xpath("//table[@id='customers']//th"));
	   
	   System.out.println("total table header----"+val.size());
	   
	   for(int i=0;i<val.size();i++) {
		   
		   WebElement tst=val.get(i);
		   
		   String txt=tst.getText();
		   
		   System.out.println(txt);
	   }
	   
	   //table body;
	   
	   List<WebElement>tbody=driver.findElements(By.xpath("//table[@id='customers']//tr/td[2]"));
	   
	   System.out.println("total data in in the body---"+tbody.size());

	   for(int i=0;i<tbody.size();i++) {
		   
		   WebElement tst=tbody.get(i);
		   
		   String txt=tst.getText();
		   
		  System.out.println(txt);
	   }
	   
	   //check box
	   
	   driver.findElement(By.xpath("//table[@id='customers']//tr[3]//following-sibling::td[1]//input[@type='checkbox']")).click();
	   
	   
	   driver.findElement(By.xpath("//td[text()='Jenkins']//preceding-sibling::td/input[@type='checkbox']")).click();  
   }

   @Test(enabled=false)
   public void testuploadfile() {
	   
       WebDriverManager.chromedriver().setup();
	   
	   WebDriver driver=new ChromeDriver();
	   
	   driver.manage().window().maximize();
	   
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	   driver.get("https://demo.guru99.com/test/upload/");
	   
	   File src=new File("./files/Screendemo2.png");
	  
	   WebElement val=driver.findElement(By.name("uploadfile_0"));
	   
	   val.sendKeys(src.getAbsolutePath());
	   
	   driver.findElement(By.id("terms")).click();
	   
	   driver.findElement(By.id("submitbutton")).click();
	   
	//   WebElement txt=driver.findElement(By.xpath("(//center)[2]"));
	   
	 //  System.out.println(txt.getText());
   }
  
   @Test(enabled=false)
   public void testheadless() {
	   
	   WebDriver driver=new HtmlUnitDriver();
	    driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   driver.get("https://demo.guru99.com/test/upload/");
	   String title=driver.getTitle();
	   System.out.println(title);
   }
   
   @Test(enabled=false)
   public void testloginPage1() {
	   
	   WebDriverManager.chromedriver().setup();
	   WebDriver driver=new ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	   Page1 val=PageFactory.initElements(driver,Page1.class);
	   val.logincrm("Admin","admin123");
	   System.out.println(driver.getTitle());
   }
   
   @Test(enabled=false)
   public void testloginPage2() {
	   
	   WebDriverManager.chromedriver().setup();
	   WebDriver driver=new ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	   Page2 obj=PageFactory.initElements(driver, Page2.class);
	   
	   obj.testLoging("Admin","admin123");
	     
   }
   
   @Test(enabled=false)
   public void testExcel1() throws IOException {
	   
	   File src=new File("./Excel/testsheet.xlsx");
	   FileInputStream fis=new FileInputStream(src);
	   XSSFWorkbook wb=new XSSFWorkbook(fis);
	   XSSFSheet sh=wb.getSheet("sheet1");
	   
	   String cell1=sh.getRow(0).getCell(0).getStringCellValue();
	   String cell2=sh.getRow(0).getCell(1).getStringCellValue();
	   
	   System.out.println(cell1+" "+cell2);
	   
	   wb.close();
	   
   }
   @Test(enabled=false)
   public void testExcel2() throws Exception{
	   
	   File src=new File("./Excel/testsheet.xlsx");
	   FileInputStream fis=new FileInputStream(src);
	   XSSFWorkbook wb=new XSSFWorkbook(fis);
	   XSSFSheet sh=wb.getSheet("sheet1");
	   
	   int row=sh.getLastRowNum();
	   
	   for(int i=0;i<row+1;i++) {
		   
		   String val1=sh.getRow(i).getCell(0).getStringCellValue();
		   
		   String val2=sh.getRow(i).getCell(0).getStringCellValue();
		   
		   System.out.println(val1+" "+val2);
	   }
	   
	   wb.close();
   }
   @Test(enabled=false)
   public void testWritesheet() throws IOException {
	   
	   File src=new File("./Excel/testsheet.xlsx");
	   FileInputStream fis=new FileInputStream(src);
	   XSSFWorkbook wb=new XSSFWorkbook(fis);
	   XSSFSheet sh=wb.getSheet("sheet1");
	   
	   FileOutputStream fout=new FileOutputStream(src);
	   
	   sh.getRow(0).createCell(2).setCellValue("Mahesha");
	   
	   sh.getRow(1).createCell(2).setCellValue(1234);
	   
	   wb.write(fout);
	   
	   wb.close();
   }
 @Test
 public void testsauce() {
	 
	 WebDriver driver=new ChromeDriver();
	 
	 driver.get("https://www.saucedemo.com/");
	 
	 System.out.println(driver.getTitle());
	 
	 driver.close();
 }
}