package sele2;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelfile {

	XSSFWorkbook wb;
	XSSFSheet sh;
	
	public Excelfile(String path) {
		try {
		File src=new File(path);
		
		FileInputStream fis=new FileInputStream(src);
		
		wb=new XSSFWorkbook(fis);
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public String sheetval(int sheet,int row,int cell) {
		
		sh=wb.getSheetAt(sheet);
		
		String data=sh.getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	public int rowval(int row) {
		
		int count=wb.getSheetAt(row).getLastRowNum();
		
		return count+1;
	}
}
