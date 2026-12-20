package Selen;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelSheet {

	XSSFWorkbook wb;
	
	XSSFSheet sh;
	
	public  ExcelSheet(String sheet) {
		try {
		File src=new File(sheet);
		
		FileInputStream fis=new FileInputStream(src);
		
		wb=new XSSFWorkbook(fis);
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public String sheet(String sheet,int row,int cell) {
		
		sh=wb.getSheet(sheet);
		String data=sh.getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	public int row(int sheet) {
		
		int row=wb.getSheetAt(sheet).getLastRowNum();
		
		return row+1;
		
		
	}
	
}
