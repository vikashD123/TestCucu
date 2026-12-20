package sele2;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class Utilityconfig1 {

	Properties prop;
	
	public Utilityconfig1() {
		try {
		File src=new File("./Property/Config.property");
		FileInputStream fis=new FileInputStream(src);
		prop=new Properties();
		prop.load(fis);
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public String url() {
		return prop.getProperty("URL");
	}
	
	
}
