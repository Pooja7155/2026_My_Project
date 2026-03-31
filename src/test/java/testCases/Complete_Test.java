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
import pages.Complete_Page;
import pages.Inventory_Page2;
import pages.LoginPage;
import utility.ReadData;
import utility.captureScreenshot;  

public class Complete_Test extends TestBase

{
	Inventory_Page2 invent;
    LoginPage login;
    CartPage cart;
    Checkout1_Page checkout1;
    Checkout2_Page checkout2;
    Complete_Page  complete;
    
    
    @BeforeMethod
    public void setup() throws InterruptedException, IOException
    {
        initialization();

        login = new LoginPage();
        invent = new Inventory_Page2();
        cart = new CartPage();
        checkout1 = new Checkout1_Page();
        checkout2 =new Checkout2_Page();
        complete = new Complete_Page();
        

        login.logintoapp();
        invent.add6products();
        invent.clickoncartcount();

        // Go to checkout step 1 page
        cart.verifycheckoutBtn(); // <-- make sure you have this method in CartPage
        checkout1.verifycontinueBtn();
        checkout2.verifyFinishBtn();
    }
    
 @Test (priority = 1,enabled = true)
    public void verifycompleteTitle() throws EncryptedDocumentException, IOException
    {
    	String exptitle5 = ReadData.readExcel(0, 17); // Checkout: Complete! (0.17)
        String acttitle5 = complete.verifycompleteTitle();
        Assert.assertEquals(exptitle5, exptitle5);
        Reporter.log("Title message of complete page = "+ exptitle5);
    }
    
    
 @Test (priority = 3,enabled = true)
    public void verifyconfirminfo() throws EncryptedDocumentException, IOException
    {
    	String expmsg6= ReadData.readExcel(0, 18);  // Thank you for your order! (0,18)
    	String actlmsg6=complete.verifyconfirmmessage();
    	Assert.assertEquals(expmsg6, actlmsg6);
    	Reporter.log("Confirm message text = "+ actlmsg6);
    }
    
 @Test (priority = 2,enabled = true)
    public void verifyBackButton() throws EncryptedDocumentException, IOException
    {
    	String expurl7 = ReadData.readExcel(0, 19);  // https://www.saucedemo.com/inventory.html (0,19)
        String acturl7 = complete.verifybackBtn();
        Assert.assertEquals(expurl7, acturl7);
        Reporter.log("After click on Back btn URL = "+ acturl7);
    }
    
   
    
    
    
    
    
    @AfterMethod public void closeBrowser(ITestResult it) throws IOException 
    { if(it.FAILURE== it.getStatus()) 
    	
    { captureScreenshot.screenshot(it.getName()); }
    driver.close(); }

    }

