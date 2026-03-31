package pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import base.TestBase;
import utility.ReadData;

public class LoginPage extends TestBase
{
	//Object Repository
	@FindBy (xpath="//input[@name='user-name']") private WebElement usertxtbox;
	@FindBy (xpath="//input[@name='password']") private WebElement passtxtbox;
	@FindBy (xpath="//input[@name='login-button']") private WebElement LoginBtn;
	
	//Constructor
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	//Encapsulation used here
	public String logintoapp() throws IOException
	{
		
		logger=report.createTest("login to sauce lab");
		
		usertxtbox.sendKeys(ReadData.readPropertyFile("Username"));
		logger.log(Status.INFO, "Username is entered");
	
		passtxtbox.sendKeys(ReadData.readPropertyFile("Password"));
		logger.log(Status.INFO, "password is entered");
	
		LoginBtn.click();
		logger.log(Status.INFO, "Login btn is clicked");
		logger.log(Status.PASS, "Login is successful");
		return driver.getCurrentUrl();
		
	}
	
 public String VerifyTitleofApp()
 {
	          logger=report.createTest("Verify Title of App");
	          logger.log(Status.PASS, "Title is correct");
	           return driver.getTitle();
 }
 
 public String URLofApp()
 
 {  
	 
	 logger=report.createTest("Verify URL of App");
	 logger.log(Status.PASS, "URL is correct");
	 return driver.getCurrentUrl();
 }
 
 //Multicreds Data provider TestnG
 public String loginwithmulticreds(String un, String pass)
 {
	 usertxtbox.sendKeys(un);
	 passtxtbox.sendKeys(pass);
	 LoginBtn.click();
	 return driver.getCurrentUrl(); 
	 
	 
 }
}
