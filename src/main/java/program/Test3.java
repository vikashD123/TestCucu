package program;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class Test3 {

	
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
	public void testrevEch() {
		
		String str="hi this is java";
		
		String[]sp=str.split(" ");
		
		String rev="";
		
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
	public void testCountWords() {
		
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
	public void testRemoDupWord() {
		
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
	public void testRemoDupWord2() {
		
		String str="java is easy java is good";
		
		String[]sp=str.split(" ");
		
		Set<String>set=new LinkedHashSet<>();
		
		for(String name:sp) {
			
			set.add(name);
		}
		for(String val:set) {
			System.out.println(val);
		}
	}
	@Test(enabled=false)
	public void testRemoDupCh() {
		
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
			
			System.out.println("words are ana");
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
		int no=0;
		int sp=0;
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(ch>='A'&ch<='Z') {
				
				up++;
			}
			else if(ch>='a'&ch<='z') {
				lo++;
			}
			else if(ch>='0'&ch<='9') {
				no++;
			}
			else {
				sp++;
			}
		}
		System.out.println(up+" "+lo+" "+no+" "+sp);
	}
	@Test(enabled=false)
	public void testHighestLenghth() {
		
		String str="Bangalore is a green city";
		
		String[]sp=str.split(" ");
		
		int max=0;
		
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
	public void testLowest() {
		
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
	public void testcounthihval() {
		
		String str="apple Juice apple Juice orange red blue";
		
		HashMap<String,Integer>map=new HashMap<>();
		
		String[]sp=str.split(" ");
		
		for(String name:sp) {
			
			map.put(name,map.getOrDefault(name,0)+1);
		}
		if(map.containsKey("apple")) {
			
			System.out.println("apple------"+map.get("apple"));
		}
		if(map.containsKey("Juice")) {
			
			System.out.println("juice------"+map.get("Juice"));
		}
	}
	@Test(enabled=false)
	public void test3Array() {
		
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
	public void test2array() {
		
		int[]a={1,2,3,4};
		int[]b={1,2};
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=0;j<b.length;j++) {
				
				if(a[i]==b[j]) {
					
					System.out.println(a[i]);
				}
			}
		}
	}
	@Test(enabled=false)
	public void testarrangeDesc() {
		
		int[]a={2,6,3,8,1,7};
		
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
	public void testarrageDesCh() {
		
		String str="afczegb";
		
		char[]ch=str.toCharArray();
		
		char temp=0;
		
		for(int i=0;i<str.length();i++) {
			
			for(int j=i+1;j<str.length();j++) {
				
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
	@Test(enabled=false)
	public void test2NdHighest(){
		
		int[]a={1,2,3,4,5,6,7,8};
		int temp=0;
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]>a[i]) {
					
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println(a[a.length-2]);
		
	}
	@Test(enabled=false)
	public void testPrimeno() {
		
		int no=7;
		
		int temp=0;
		
		int j=2;
		
		if(no%j==0) {
			
			temp=temp+1;
		}
		if(temp==0) {
			System.out.println("no is prime");
		}
		else {
			System.out.println("no is not prime");
		}
	}
	@Test(enabled=false)
	public void testRev() {
		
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
	@Test
	public void testremdupno() {
		
		int[]a={9,0,9,7,0,7,5,0,5,4,0,4};
		
		Set<Integer>set=new LinkedHashSet<>();
		
		for(int val:a) {
			
			set.add(val);
		}
		System.out.println(set);
	}
}
