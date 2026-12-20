package sele2;

import java.io.File;
import java.io.FileInputStream;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateDataSheet {

	XSSFWorkbook wb;
	XSSFSheet sh;
	
	public CreateDataSheet(String path)  {
		try {
		File src=new File(path);
		FileInputStream fis=new FileInputStream(src);
		wb=new XSSFWorkbook(fis);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public String sheet(String val,int row,int cell) {
		
		sh=wb.getSheet(val);
		String data=sh.getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	public int row(int sheet) {
		
		int row=wb.getSheetAt(sheet).getLastRowNum();
		
		return row+1;
		
	}
}
