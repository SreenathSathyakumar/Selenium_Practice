package seleniumConcepts;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadExcel {
	@Test
public void readexcel() throws IOException {
	
		 File f = new File("./Resource/Details.xlsx");
	      FileInputStream fis = new FileInputStream(f);
	
	try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
		XSSFSheet sheet= workbook.getSheet("Details");
		
		int rownum=sheet.getLastRowNum();
		System.out.println(rownum);
		for(int i=0;i<=rownum;i++) {
			XSSFRow row = sheet.getRow(i);
			for(int j=0;j<row.getLastCellNum();j++) {
				XSSFCell cell = row.getCell(j);
				System.out.println(cell.toString());
			}
		}
	}
}
}
