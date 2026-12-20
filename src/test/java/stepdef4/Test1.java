package stepdef4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class Test1 {

	@Test(enabled=false)
	public void testPali() {
		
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
	public void testcountWord() {
		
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
	public void testRemoword1() {
		
		String str="java is easy java is good language";
		
		String val="";
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			if(!val.contains(name+" ")) {
				
				val+=name+" ";
			}
		}
		System.out.println(val);	
	}
	@Test(enabled=false)
	public void testRemDupw() {
		
		String str="java is easy java is good lang";
		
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
	public void testRemDupCh() {
		
		String str ="java is easy java is good";
		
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
	public void testAna() {
		
		String str1="Earth";
		String str2="Heart";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		
		char[]ch1=str1.toCharArray();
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
	public void testHihlentg() {
		
		String str="Bangalore is green city";
		int max=0;
		String[]sp=str.split(" ");
		String val="";
		for(String name:sp) {
			if(name.length()>max) {
				
				max=name.length();
				val=name;	
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testLow() {
		
		String str="Bangalore is a green city";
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
	public void testSp() {
		
		String str="ASad123@#$%^";
		int up=0;
		int lo=0;
		int sp=0;
		int no=0;
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			if(ch>='A'&&ch<='Z') {
				up++;
			}
			else if(ch>='a'&&ch<='z') {
				lo++;
			}
			else if(ch>='0'&&ch<='9') {
				no++;
			}
			else {
				sp++;
			}
		}
		System.out.println(up+" "+lo+" "+no+" "+sp);
	}
	
}
