package testngcucu;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class abc {

	@Test(enabled=false)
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
	@Test(enabled=false)
	public void testarm() {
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
	public void testphabo() {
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
	public void testfidsttringnotdup() {
		
		String str="swiss";
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				
				System.out.println(ch);
				break;
			}
		}
	}
	@Test(enabled=false)
	public void testrev() {
		
		String str="hi this is java";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
	}
	@Test(enabled=false)
	public void testRevEch() {
		String str="hi this is java";
		String rev="";
		String[]sp=str.split(" ");
		for(String name:sp) {
			String val=" ";
			for(int i= name.length()-1;i>=0;i--) {
				val=val+name.charAt(i);
			}
			rev=rev+val;
		}
		System.out.println(rev);
	}
	@Test(enabled=false)
	public void testcountWords() {
		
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
	public void testcountch() {
		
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
	public void testAna() {
		
		String str1="Listen";
		String str2="Silent";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		if(str1.length()==str2.length()) {
			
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
	}
	@Test(enabled=false)
	public void remodup1() {
		
		String str="java is easy java is good";
		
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
	public void testremodup2() {
		String str="java is easy java is good";
		
		Set<String>set=new LinkedHashSet<>();
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			set.add(name);
		}
		for(String name:set) {
			System.out.println(name);
		}
	}
	@Test(enabled=false)
	public void testremodupch() {
		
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
	@Test
	public void testMatchArray() {
		
		
	}
}
