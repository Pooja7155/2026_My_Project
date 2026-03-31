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
import pages.CartPage;
import pages.Checkout1_Page;
import pages.Checkout2_Page;
import pages.Inventory_Page2;
import pages.LoginPage;
import utility.ReadData;
import utility.captureScreenshot;

public class Checkout2_Test extends TestBase
{
	Inventory_Page2 invent;
    LoginPage login;
    CartPage cart;
    Checkout1_Page checkout1;
    Checkout2_Page checkout2;
    
    @BeforeMethod
    public void setup() throws InterruptedException, IOException
    {
        initialization();

        login = new LoginPage();
        invent = new Inventory_Page2();
        cart = new CartPage();
        checkout1 = new Checkout1_Page();
        checkout2 =new Checkout2_Page();

        login.logintoapp();
        invent.add6products();
        invent.clickoncartcount();

        // Go to checkout step 1 page
        cart.verifycheckoutBtn(); // <-- make sure you have this method in CartPage
        checkout1.verifycontinueBtn();
    }
    
    
    
    
 @Test (priority = 1,enabled = true)
    public void verifycheckoutTitle() throws EncryptedDocumentException, IOException
    {
    	String exptitle4 = ReadData.readExcel(0, 13);  // Checkout: Overview (0,13)
        String acttitle4 = checkout2.verifycheckoutTitle();
        Assert.assertEquals(exptitle4, acttitle4);
        Reporter.log("Title of Checkout2 = " +acttitle4);
    }
    
    
 @Test (priority = 2,enabled = true)
    public void verifycancelbtn() throws EncryptedDocumentException, IOException
    {
    	String exp5 = ReadData.readExcel(0, 14);  // https://www.saucedemo.com/inventory.html (0,14)
        String act5 = checkout2.verifycancelbtn2();
        Assert.assertEquals(exp5, act5);
        Reporter.log("After Click on Cancel from checkout2 page = " +act5);
    }
    

 @Test (priority = 4,enabled = true)
    public void verifyfinish() throws EncryptedDocumentException, IOException
    {
    	String exp6 = ReadData.readExcel(0, 15);  // https://www.saucedemo.com/checkout-complete.html  (0,15)
        String act6 = checkout2.verifyFinishBtn();
        Assert.assertEquals(exp6, act6);
        Reporter.log("After Click on Finish from checkout2 page = " +act6);
    }
    
   
 @Test (priority = 3,enabled = true)
    public void verifypaymentinfo() throws EncryptedDocumentException, IOException
    {
    	String explable3="Payment Information:";  // Payment Information: (0,16)
    	String actlable3=checkout2.verifyInfomsg();
    	Assert.assertEquals(explable3, actlable3);
    	Reporter.log("Product lable = "+ actlable3);
    		
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @AfterMethod public void closeBrowser(ITestResult it) throws IOException 
    { if(it.FAILURE== it.getStatus()) 
    	
    { captureScreenshot.screenshot(it.getName()); }
    driver.close(); }

    	}

