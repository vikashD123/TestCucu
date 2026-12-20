package Stepdef3;

import java.io.File;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Program {

	@Test(enabled=false)
	public void testPaliNo() {
		
		int no=121;
		int temp=no;
		int rev=0;
		int rem;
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
	@Test(enabled=false)
	public void teatPaliString() {
		
		String str1="aba";
		
		String str2="Heart";
		
		String val1="";
		String val2="";
		
		for(int i=str1.length()-1;i>=0;i--) {
			
			val1=val1+str1.charAt(i);
			
		}
		for(int j=str2.length()-1;j>=0;j--) {
			val2=val2+str2.charAt(j);
		}
		if(str1.equals(val2)) {
			System.out.println(val1+"is palindrome");
		}
		else {
			System.out.println(val1+"is not palindrome");
		}
	 if(str2.equals(val2)) {
			System.out.println(val2+" is palindrome");
		}
	 else {
		 System.out.println(val2+" is not palindrome");
	 }
		
	}
	@Test(enabled=false)
	public void testArm() {
		
		int no=153;
		int temp=no;
		int rev=0;
		int rem;
		while(temp>0) {
			rem=temp%10;
			rev=rev+(rem*rem*rem);
			temp=temp/10;
		}
		if(no==rev) {
			System.out.println("no is arm");
		}
		else {
			System.out.println("no is not arm");
		}
	}
	@Test(enabled=false)
	public void testPhabo() {
		int a=0;
		int b=1;
		int c;
		for(int i=0;i<10;i++) {
			
			c=a+b;
			System.out.println(c);
			a=b;
			b=c;
		}
	}
	@Test(enabled=false)
	public void testRev() {
		String str="hi this is java";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
	}
	@Test(enabled=false)
	public void testrevEch() {
		String str="hi this is java";
		String rev="";
		String[]sp=str.split(" ");
		for(String name:sp) {
			String  val=" ";
			
			for(int i=name.length()-1;i>=0;i--) {
				
				val=val+name.charAt(i);
			}
			rev=rev+val;
		}
		System.out.println(rev);
	}
	@Test(enabled=false)
	public void testcountword() {
		
		String str="hi this is java hi this";
		HashMap<String,Integer>map=new HashMap<>();
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			if(map.get(name)!=null) {
				
				map.put(name,map.get(name)+1);
			}
			else {
				map.put(name,1);
			}
		}
		System.out.println(map);
		
	}
	@Test(enabled=false)
	public void testcountCh() {
		
		String str="hi this is java";
		
		HashMap<Character,Integer>map=new HashMap<>();
		
		for(int i=0;i<str.length();i++) {
			
			if(map.containsKey(str.charAt(i))) {
				
				int count=map.get(str.charAt(i));
				map.put(str.charAt(i),++count);
			}
			else {
				map.put(str.charAt(i),1);
			}
		}
		System.out.println(map);
		
	}
	@Test(enabled=false)
	public void testremodupWord1() {
		
		String str="java is easy java is good";
		
		//String val="";
		
		Set<String>set=new LinkedHashSet<>();
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			set.add(name);
		}
		for(String val:set) {
			
			System.out.println(val);
		}
	}
	@Test(enabled=false)
	public void testRemDupWord() {
		
		String str="java is easy java is good";
		
		String val="";
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			if(!name.contains(name+" ")) {
				
				val+=name+" ";
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testcountmax() {
		
		String str="Bangalore is green city";
		
		String val="";
		
		int max=0;
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			if(name.length()>max) {
				
				max=name.length();
				val=name;
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testRemoword() {
		
		String str="java is easy java is good";
		
		String val=" ";
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			if(!val.contains(name+" ")) {
				
				val+=name+" ";
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testremch() {
		
		String str="java is easy java is good";
		
		String val="";
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(val.indexOf(ch)<0) {
				val+=ch;
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testcountmin() {
		String str="Bangalore is green city";
		String val="";
		String[]sp=str.split(" ");
		
		int min=sp[0].length();
		
		for(String name:sp) {
			
			if(name.length()<min) {
				
				min=name.length();
				val=name;
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testlenght() {
		
		String str="VIDVIDVID";
		String val="VID";
		
		int count=str.length()-str.replace("VID","").length();
		
		count/=val.length();
		
		System.out.println(count);
	}
	
	@Test(enabled=false)
	public void testAna() {
		
		String str1="Heart";
		String str2="Earth";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		
		char[] ch1=str1.toCharArray();
		char[]ch2=str2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1,ch2)) {
			
			System.out.println("words are ana");
		}
		else {
			System.out.println("words are not ana");
		}
	}
	@Test(enabled=false)
	public void testSp() {
		String str="ABxyz123@#$%";
		
		int up=0;
		int lo=0;
		int sp=0;
		int no=0;
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			if(ch>='A'&&ch<'Z') {
				
				up++;
			}
			else if(ch>='a'&&ch<='z') {
				
				lo++;
			}
			else if(ch>='0' &&ch<='9') {
				no++;
			}
			else {
				sp++;
			}
		}
		System.out.println(up+" "+lo+" "+no+" "+sp);
	}
	@Test(enabled=false)
	public void testhighestacc() {
		
		String str="apple Juice apple Juice orange red blue";
		
		HashMap<String,Integer>map=new HashMap<>();
		
		String[]sp=str.split(" ");
			
		for(String name:sp) {
			
			map.put(name,map.getOrDefault(name,0)+1);
		}
		if(map.containsKey("apple")) {
			System.out.println("apple-----"+map.get("apple"));
		}
		if(map.containsKey("Juice")) {
			System.out.println("juice=----------"+map.get("Juice"));
		}
	
	}
	@Test(enabled=false)
	public void test3dArray() {
		
		int[]a={1,2,3,4,5,6,7};
		int[]b={1,2,3,4,5};
		int[]c={1,2,3};
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				for(int k=0;k<c.length;k++) {
					
					if(a[i]==b[j]&a[i]==c[k]) {
						
						System.out.println(a[i]);
					}
				}
			}
		}
	}
	@Test(enabled=false)
	public void testcount() {
		
		String str="java,selenium,javascript,java,dotnet,selenium";
		
		String[]sp=str.split(",");
		
		HashMap<String,Integer>map=new HashMap<>();
		
		for(String name:sp) {
			
			if(map.get(name)!=null) {
				
				map.put(name,map.get(name)+1);
			}
			else {
				map.put(name,1);
			}
		}
		System.out.println(map);
	}
	
	@Test(enabled=false)
	public void testarrangeinDes() {
		
		int[] no={6,2,8,1,9,3,22,3,4};
        int temp=0;
         
        for(int i=0;i<no.length;i++) {
        	
        	for(int j=i+1;j<no.length;j++) {
        		
        		if(no[i]<no[j]) {
        			
        			temp=no[i];
        			no[i]=no[j];
        			no[j]=temp;
        		}
        	}
        	
        }
        for(int i=0;i<no.length;i++) {
        	System.out.println(no[i]);
        }
	}
	@Test(enabled=false)
	public void testdes() {
		
		String str="aedghbc";
		
		char temp=0;
		
		char[]ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			
			for(int j=i+1;j<ch.length;j++) {
				
				if(ch[i]<ch[j]) {
					
					temp=ch[i];
					ch[i]=ch[j];
					ch[j]=temp;
				}
			}
		}
		for(int i=0;i<ch.length;i++) {
			System.out.println(ch[i]);
		}
	}
	@Test(enabled=false)
	public void test2ndHigest() {
		
		int[]a={1,2,3,4,5,6,7,8};
		int temp=0;
		
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]>a[j]) {
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			
		}
		System.out.println(a[a.length-2]);
	}
	@Test(enabled=false)
	public void testPrime() {
		
		int no=7;
		
		int temp=0;
		
		for(int i=2;i<no;i++) {
			
			if(no%i==0) {
				
				temp=temp+1;
			}
		}
		if(temp==0) {
			System.out.println("no is prime");
		}
		else {
			System.out.println("no is not prime");
		}
	}
	@Test(enabled=false)
	public void testRevNo() {
		
		int no=123456;
		int temp=no;
		int rev=0;
		int rem;
		
		while(temp!=0) {
			
			rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		System.out.println(rev);
	}
	@Test(enabled=false)
	public void testRemDupNo() {
		
		int[]a={9,0,9,7,0,7,5,0,5,4,0,4};
		
		Set<Integer>set=new LinkedHashSet<>();
		
		for(int val:a) {
			
			set.add(val);
		}
		for(int no:set) {
			System.out.println(no);
		}
	}
	
	@Test(enabled=false)
	public void testChromeoptions() {
		
		ChromeOptions opt=new ChromeOptions();
		
		opt.setAcceptInsecureCerts(true);
		
		opt.addExtensions(new File("./Extention/vk.crx"));
		
		opt.setExperimentalOption("excludeSwitches",Arrays.asList("enable-automation"));
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://www.cacert.org/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
	}
	@Test(enabled=false)
	public void testuploadfile() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		File src=new File("./files/Screendemo2.png");
		
		WebElement val=driver.findElement(By.id("uploadfile_0"));
		
		val.sendKeys(src.getAbsolutePath());
		
		driver.findElement(By.cssSelector("#terms")).click();
		
		driver.findElement(By.name("send")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		
		WebElement success=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("res")));
		
		String text=success.getText();
		
		System.out.println(text);
	}
	
	
	
}