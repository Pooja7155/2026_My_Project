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
import pages.Inventory_Page2;
import pages.LoginPage;
import utility.ReadData;
import utility.captureScreenshot;

public class Checkout1_Test extends TestBase
{
	Inventory_Page2 invent;
    LoginPage login;
    CartPage cart;
    Checkout1_Page checkout1;
    
    
 @BeforeMethod
    public void setup() throws InterruptedException, IOException
    {
        initialization();

        login = new LoginPage();
        invent = new Inventory_Page2();
        cart = new CartPage();
        checkout1 = new Checkout1_Page();

        login.logintoapp();
        invent.add6products();
        invent.clickoncartcount();

        // Go to checkout step 1 page
        cart.verifycheckoutBtn(); // <-- make sure you have this method in CartPage
    }
	
    
    
   
 @Test (priority = 1,enabled = true)
    public void verifycheckoutTitle() throws EncryptedDocumentException, IOException
    {
        String exptitle2 = ReadData.readExcel(0, 10); //  Checkout: Your Information  (0,10)
        String acttitle2 = checkout1.verifycheckoutTitle();
        Assert.assertEquals(exptitle2, acttitle2);
        Reporter.log("Checkout1 Title = "+acttitle2);
    }

 @Test (priority = 2,enabled = true)
    public void verifycancel() throws EncryptedDocumentException, IOException
    {
        String expurl3 = ReadData.readExcel(0, 11); // https://www.saucedemo.com/cart.html (0,11)
        String acturl3 = checkout1.verifycancelbtn();
        Assert.assertEquals(expurl3, acturl3);
        Reporter.log("After click on cancel from cart = "+acturl3);
    }
  

 @Test (priority = 3,enabled = true)
    public void verifycontinue123() throws EncryptedDocumentException, IOException
    {
        String expurl4 = ReadData.readExcel(0, 12); // https://www.saucedemo.com/checkout-step-two.html (0,12)
        String acturl4 = checkout1.verifycontinueBtn(); // <-- corrected method call
        Assert.assertEquals(expurl4, acturl4);
        Reporter.log("After click on continue from cart = "+acturl4);
    }
    
    
 @AfterMethod 
 public void closeBrowser(ITestResult it) throws IOException 
    { 
	 if(it.FAILURE== it.getStatus()) 
    	
    { captureScreenshot.screenshot(it.getName()); }
    driver.close(); 
    }

}
	

