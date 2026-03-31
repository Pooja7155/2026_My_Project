package testCases;

import java.io.IOException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import pages.LoginPage;
import utility.captureScreenshot;

public class Multi_Cred_Data_Provider extends TestBase


{
	LoginPage login;
	@BeforeMethod
	
	public void setup() throws InterruptedException, IOException
	{
		initialization();
		login=new LoginPage();
		
	}
	
	
	@DataProvider(name="Credentials")
	public Object [] [] getData()
	{
		return new Object[] []
				{
		
			   {"standard_user", "secret_sauce"},
			       {"locked_out_user", "secret_sauce"},
			       {"problem_user", "secret_sauce"},
			       {"performance_glitch_user", "secret_sauce"},
			       {"error_user", "secret_sauce"},
			       {"visual_user", "secret_sauce"},
				
				
				/*  {"standard_user", "secret_sauce"},		// correct id correct pass
				  {"standard_user1", "secret_sauce"},	// i id c p
				  {"standard_user", "secret_sauce1"},	//c id i p
				  {"standard_user", "secret_sauce1"},*/	// i id in p
	};
				
	}
	
	
@Test (dataProvider= "Credentials")
public void loginwithmulticreds (String un, String pass)
{
	SoftAssert s=new SoftAssert();
	String expURL5="https://www.saucedemo.com/inventory.html";
	String actURL5= login.loginwithmulticreds(un, pass);
	s.assertEquals(expURL5, actURL5);
	s.assertAll();
}
	


@AfterMethod
public void closeBrowser(ITestResult  it) throws IOException
{
	 
	  if(it.FAILURE== it.getStatus())
	  {
		captureScreenshot.screenshot(it.getName());
	  }
	  
	  
	  
	  driver.close();
}
	

}
