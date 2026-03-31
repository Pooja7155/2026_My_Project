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
import pages.Inventory_Page2;
import pages.LoginPage;
import utility.ReadData;
import utility.captureScreenshot;

public class Cart_Test3 extends TestBase
{
	Inventory_Page2 invent;
    LoginPage login;
    CartPage cart;
    
@BeforeMethod
    public void setup() throws InterruptedException, IOException
    {
    	initialization();

        login = new LoginPage();
        invent = new Inventory_Page2();
        cart = new CartPage();
        
        login.logintoapp();
        invent.add6products();
        invent.clickoncartcount();
    }
	
	
@Test (priority = 1,enabled = true)
	public void verifyCarttitle() throws EncryptedDocumentException, IOException
	{
		String expCartTitle=ReadData.readExcel(0, 7); // Your Cart (0,7)
		String actCartTitle=cart.verifycartTitle();
		Assert.assertEquals(expCartTitle, actCartTitle);
		Reporter.log("Title of cart= " + actCartTitle);
		
	}
	
	
@Test (priority = 2,enabled = true)
	public void verifycontinue() throws EncryptedDocumentException, IOException
	{
	    String expURL1=ReadData.readExcel(0, 8); //  https://www.saucedemo.com/inventory.html (0,8)
	    String actURL1=cart.verifycontinuebtn();
	    Assert.assertEquals(expURL1, actURL1);
	    Reporter.log("URL after click on continue from Cart= " + actURL1);
	}

@Test (priority = 3,enabled = true)
	public void verifycheckout() throws EncryptedDocumentException, IOException
	{
	    String expURL2=ReadData.readExcel(0, 9); // https://www.saucedemo.com/checkout-step-one.html (0,9)
	    String actURL2=cart.verifycheckoutBtn();
	    Assert.assertEquals(expURL2, actURL2);
	    Reporter.log("URL after click on Checkout from Cart= " + actURL2);
	}
    
    
	
    
    @AfterMethod
    public void closeBrowser(ITestResult it) throws IOException 
    { 
    	if(it.FAILURE== it.getStatus()) 
    	
    { 
    		captureScreenshot.screenshot(it.getName()); 
    }
    driver.close(); }

}
	

