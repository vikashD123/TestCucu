package revTestng;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class TestP {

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
		String str="Hi this is java";
		String rev="";
		String[]sp=str.split(" ");
		for(String name:sp) {
			
			String val=" ";
			
			for(int i=name.length()-1;i>=0;i--) {
				
				val=val+name.charAt(i);
			}
			rev=rev+val;
		}
	System.out.println(rev);	
	}
	@Test(enabled=false)
	public void testCountWord() {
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
	public void testCounTCh() {
		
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
	public void testremDupWord() {
		
		String str="java is good java is easy";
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
	public void testremoDupWord1() {
		String str="java is good java is easy";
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
	public void testremoch() {
		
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
	public void testHighestLenght() {
		String str="Bangalore is green city";
		int max=0;
		String val="";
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
	public void testlowestr() {
		
		String str="Bangalore is green city";
		String[]sp=str.split(" ");
		int min=sp[0].length();
		String val="";
		for(String name:sp) {
			if(name.length()<min) {
				min=name.length();
				val=name;
			}
		}
		System.out.println(val);
	}
	@Test(enabled=false)
	public void testcount() {
		String str="vidvidvid";
		String val="vid";
		int count=str.length()-str.replace("vid","").length();
		count/=val.length();
		System.out.println(count);
	}
	@Test(enabled=false)
	public void testrevint() {
		
		int no=12345;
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
	public void testPaliString () {
		
		String str1="madam";
		String str2="anam";
		
		String rev1="";
		String rev2="";
		
		for(int i=str1.length()-1;i>=0;i--) {
			rev1=rev1+str1.charAt(i);
		}
		for(int j=str2.length()-1;j>=0;j--) {
			rev2=rev2+str2.charAt(j);
		}
		if(str1.equals(rev1)) {
			System.out.println(str1+"---words are pali");
		}
		else {
			System.out.println(str1+"----words are not apli");
		}
		if(str2.equals(rev2)) {
			System.out.println(str2+"----words are apli");
		}
		else {
			System.out.println(str2+"---words are not pali");
		}
	}
	@Test(enabled=false)
	public void testAna() {
		String str1="Listen";
		String str2="Silent";
		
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
	public void testMatchIngArray() {
		
		int[]a={1,2,3,4,5,6,7,8};
		int[]b={1,2,3,4,5};
		int[]c={1,2,3,4};
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				for(int k=0;k<c.length;k++) {
					
					if(a[i]==b[j]&&a[i]==c[k]) {
						
						System.out.println(a[i]);
					}
				}
			}
			
		}
	}
	@Test(enabled=false)
	public void testArrangeDes() {
		
		int[]a={1,3,4,9,2,10,34,22};
		int temp=0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]<a[j]) {
					
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
	@Test(enabled=false)
	public void test2ndHihest() {
		
		int[]a={1,9,2,7,3,4,6};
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
	public void testAccurance() {
		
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
			System.out.println("Juice----------"+map.get("Juice"));
		}
	}
	@Test(enabled=false)
	public void testSp() {
		
		String str="abc123@#$io";
		int up=0;
		int lo=0;
		int no=0;
		int sp=0;
		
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
	@Test(enabled=false)
	public void testPrime() {
		
		int no=11;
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
	public void testarrdesString() {
		
		String str="szsabcbacba";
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
		for(int i=0;i<str.length();i++) {
			System.out.println(ch[i]);
		}
	}
	@Test
	public void testRemoDupInt() {
		
		int[]a= {9,0,9,7,0,7,5,0,5,4,0,4};
		
		Set<Integer>set=new LinkedHashSet<>();
		
		for(int val:a) {
			
			set.add(val);
		}
		System.out.println(set);
	}
}
