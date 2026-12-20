package sele2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Excel2 {

	@Test(enabled=false)
	public void testReadExcel1() throws IOException {
		
		File src=new File("./Excel/testsheet.xlsx");
		FileInputStream fis=new FileInputStream(src);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheet("sheet1");
		
		String val1=sh.getRow(0).getCell(0).getStringCellValue();
		
		String val2=sh.getRow(0).getCell(1).getStringCellValue();
		
		System.out.println(val1+"\n"+val2);
		
		wb.close();
	}
	@Test(enabled=false)
	public void testReadAllRow() throws IOException {
		File src=new File("./Excel/testsheet.xlsx");
		FileInputStream fis=new FileInputStream(src);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheet("sheet1");
		
		int row=sh.getLastRowNum();
		
		for(int i=0;i<row+1;i++) {
			
			String val1=sh.getRow(i).getCell(0).getStringCellValue();
			String val2=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println(val1+" "+val2);
		}
	}
	@Test(enabled=false)
	public void testWriteExcel() throws IOException {
		
		File src=new File("./Excel/testsheet.xlsx");
		FileInputStream fis=new FileInputStream(src);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheet("sheet1");
		
		FileOutputStream fout=new FileOutputStream(src);
		
		sh.getRow(0).createCell(3).setCellValue("vikash");
		sh.getRow(1).createCell(3).setCellValue("Kumar");
		
		wb.write(fout);
		wb.close();
	}
	
}
