package sele2;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {

	XSSFWorkbook wb;
	XSSFSheet sh;
	
	public Excel() {
		
		try {
		File src=new File("./Excel/testsheet.xlsx");
		FileInputStream fis=new FileInputStream(src);
		wb=new XSSFWorkbook(fis);
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public String sheet(String name,int row,int cell) {
		
		sh=wb.getSheet(name);
		
		String data=sh.getRow(row).getCell(cell).getStringCellValue();
		return data;
		
	}
	public int row(int rowval) {
		
		int val=wb.getSheetAt(rowval).getLastRowNum();
		
		return val+1;
	}
	
}
