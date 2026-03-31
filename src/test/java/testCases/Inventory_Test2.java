package testCases;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.TestBase;
import pages.Inventory_Page2;
import pages.LoginPage;
import utility.ReadData;
import utility.captureScreenshot;

public class Inventory_Test2 extends TestBase
{
	Inventory_Page2 invent;
    LoginPage login;

@BeforeMethod
    public void setup() throws InterruptedException, IOException
    {
        initialization();

        login = new LoginPage();
        invent = new Inventory_Page2();
        
        login.logintoapp();
    }

    //
@Test (priority = 1,enabled = true)
    public void verifyproductlable() throws EncryptedDocumentException, IOException
    {
    	String explable=ReadData.readExcel(0, 4);// Products (0,4)
    	String actlable=invent.productLable();
    	Assert.assertEquals(explable, actlable);
    	Reporter.log("Product lable = "+ actlable);
    		
    }
    
@Test (priority = 2,enabled = true)
   public void twitterlogo()
   { 
	   boolean result=invent.twitterlogo();
	   Assert.assertEquals(result, true); 
	   Reporter.log("Twitter logo is present=" +result); 
	   
   }
       
	
@Test (priority = 3,enabled = true)
   public void expandbtn()
   { 
	   boolean expandresult=invent.expandbtn(); 
	   Assert.assertEquals(expandresult, true); 
	   Reporter.log("Expand is open=" + expandresult);
	   
   }
   
@Test (priority = 4,enabled = true)
   public void verifyaddproducts() throws EncryptedDocumentException, IOException
   {
	   String Expcount=ReadData.readExcel(0, 5);// 6 (0, 5)
	   String Actcount=invent.add6products();
	   Assert.assertEquals(Expcount, Actcount);
	   Reporter.log("Actual Count after adding products=" + Actcount);
	    
   }

@Test (priority = 5,enabled = true)
	 public void afterclickonCart() throws EncryptedDocumentException, IOException
	   {
		   String expcartURL=ReadData.readExcel(0, 6); // https://www.saucedemo.com/cart.html (0,6)
		   String actcartURL=invent.clickoncartcount();
		   Assert.assertEquals(expcartURL, actcartURL);
		   Reporter.log("After click on Cart=" +actcartURL);
		    
	   }
	
/*
@Test
public void verifyremovalproducts() throws EncryptedDocumentException, IOException
{
	   String Expremcount="2";// 6 (0, 5
	   String Actremcount=invent.remove2products();
	   Assert.assertEquals(Expremcount, Actremcount);
	   Reporter.log("Actual Count after removing products=" + Actremcount);
	    
}*/



@AfterMethod 

        public void closeBrowser(ITestResult it) throws IOException 
        { 
	     if(it.FAILURE== it.getStatus()
	    		 
	    ) 
	
         { captureScreenshot.screenshot(it.getName()); }
             driver.close();
         }

	}

