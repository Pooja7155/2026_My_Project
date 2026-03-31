package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadData
{
   public static String readPropertyFile(String value) throws IOException 
   {
	Properties prop =new Properties();
   FileInputStream file=new FileInputStream("C:\\Users\\PoojaRamakantKulkarn\\eclipse-workspace\\Swag_Labs_Automation_Project1\\TestData\\Config_properties");
   prop.load(file);
   
   return prop.getProperty(value);
}
   
   public static String readExcel (int rowNum, int colNum) throws EncryptedDocumentException, IOException
   {
	  FileInputStream file=new FileInputStream("C:\\Users\\PoojaRamakantKulkarn\\eclipse-workspace\\Swag_Labs_Automation_Project1\\TestData\\Parameterization.xlsx");
      Sheet es = WorkbookFactory.create(file).getSheet("Sheet1");
        String value = es.getRow(rowNum).getCell(colNum).getStringCellValue();
        return value;
   
   }
   
   
   
   
   }
