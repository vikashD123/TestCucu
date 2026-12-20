package stepdef4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class Test2 {
	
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
	public void testPaliString() {
		
		String str1="madam";
		String str2="omni";
		
		String rev1="";
		String rev2="";
		
		for(int i=str1.length()-1;i>=0;i--) {
			rev1=rev1+str1.charAt(i);
		}
		for(int j=str2.length()-1;j>=0;j--) {
			rev2=rev2+str2.charAt(j);
		}
		if(str1.equals(rev1)) {
			System.out.println("str1 is pali ");
		}
		else {
			System.out.println("str1 is not pali");
		}
		if(str2.equals(rev2)) {
			System.out.println("str2 is pali");
		}
		else {
			System.out.println("str2 is not pali");
		}
	}
	@Test(enabled=false)
	public void testArm() {
		
		int no=371;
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
	public void testRevCh() {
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
	public void testCounCh() {
		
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
	@Test(enabled=false) ///---do it 
	public void testRemDupWord() {
		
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
	public void testremoDupword1() {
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
	@Test(enabled=false)
	public void testcountMax() {
		
		String str="Bangalore is a green city";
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
	public void testmin() {
		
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
	public void testcount() {
		String str="VIDVIDVID";
		String val="VID";
		
		int count=str.length()-str.replace("VID","").length();
		count/=val.length();
		
		System.out.println(count);
	}
	@Test(enabled=false)
	public void testrev() {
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
	@Test
	public void testmatch3array() {
		
		int[]a={1,2,3,4,5,6,7,8};
		int[]b={1,2,3,4,5,6};
		int[]c={1,2,3};
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				for(int k=0;k<c.length;k++) {
					
					if(a[i]==b[j] &&a[i]==c[k]) {
						
						System.out.println(a[i]);
					}
				}
			}
		}
	}
}
