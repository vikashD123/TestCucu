package program;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class Test6 {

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
	public void testRevCh() {
		
		String str="hi this is java";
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
				map.put(name, 1);
			}
		}
		System.out.println(map);
	}
	@Test(enabled=false)
	public void testCountCh() {
		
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
	public void testremodupword() {
		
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
	public void testRemDup2() {
		
		String str="java is easy java is good";
		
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
	public void testRemDupch() {
		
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
	public void testAna() {
		
		String str1="listen";
		String str2="silent";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		char[]ch1=str1.toCharArray();
		char[]ch2=str2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1,ch2)) {
			
			System.out.println("words are aana");
		}
		else {
			System.out.println("words are not ana");
		}
	}
	@Test(enabled=false)
	public void testSp() {
		
		String str="abC123@#$io";
		
		int up=0;
		int lo=0;
		int sp=0;
		int no=0;
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			if(ch>='A'& ch<='Z') {
				up++;
			}
			else if(ch>='a'&ch<='z') {
				lo++;
			}
			else if(ch<='0'&ch<='9') {
				no++;
			}
			else {
				sp++;
			}
		}
		System.out.println(up+" "+lo+" "+no+" "+sp);
	}
	@Test(enabled=false)
	public void testhighestlength() {
		
		String str="Bangalore is green city";
		
		String val=" ";
		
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
	public void testLowestLength() {
		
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
	public void testCount() {
		
		String str="VIDVIDVID";
		String val="VID";
		int count=str.length()-str.replace("VID","").length();
		
		count/=val.length();
		
		System.out.println(count);
	}
	@Test(enabled=false)
	public void testcountHihestAcc() {
		String str="apple Juice apple Juice orange red blue";
		HashMap<String,Integer>map=new HashMap<>();
		String[]sp=str.split(" ");
		for(String name:sp) {
			
			map.put(name,map.getOrDefault(name,0)+1);
		}
		if(map.containsKey("apple")) {
			System.out.println(map.get("apple"));
		}
		if(map.containsKey("Juice")) {
			System.out.println(map.get("Juice"));
		}
	}
	@Test(enabled=false)
	public void test3Array() {
		
		int[]a={1,2,3,4,5,6};
		int[]b={1,2,3,4,5};
		int[]c={1,2,3};
		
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
	public void testArrangeDesNo() {
		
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
	public void testarrdesCh() {
		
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
	public void test2ndhighest() {
		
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
	public void testrevNo() {
		
		int a=12345;
		int temp=a;
		int rev=0;
		int rem;
		
		while(temp!=0) {
			rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		System.out.println(rev);
	}
	@Test
	public void testremdupno() {
		
		int[]a={9,0,9,7,0,7,5,0,5,4,0,4};
		
		Set<Integer>set=new LinkedHashSet<>();
		
		for(int no:a) {
			
			set.add(no);
		}
		System.out.println(set);
	}
}
