package seleniumConcepts;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelFileHandling {
@Test
	public void fHandling() {
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("first");
		XSSFRow row= sheet.createRow(0);
		XSSFCell cell = row.createCell(0);
		cell.setCellValue("hello world");
		
		 File f = new File("./Resource/Details.xlsx");
	      try {
			FileOutputStream i = new FileOutputStream(f);
			try {
				workbook.write(i);
				workbook.close();
				System.out.println("sucess");

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	
}
