package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackIntoExcel {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream("./resources/testData_.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
		Cell c = row.createCell(4);
		c.setCellValue("fail");
		FileOutputStream fos=new FileOutputStream("./resources/testData_.xlsx");
		
		wb.write(fos);
		wb.close();
	}

}
