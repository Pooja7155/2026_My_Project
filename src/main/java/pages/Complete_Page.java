package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

public class Complete_Page extends TestBase
{
  @FindBy (xpath="//span[text()='Checkout: Complete!']") private WebElement  CompleteTitle;
  @FindBy (xpath="//h2[text()='Thank you for your order!']") private WebElement  ConfirmText;
  @FindBy (xpath="//button[@name='back-to-products']") private WebElement  BackButton;
  
  
//Constructor 
	{ 
		PageFactory.initElements(driver, this);
	} 
	
	// Verify Cart Title
		public String verifycompleteTitle()
		{
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOf(CompleteTitle));
		    return CompleteTitle.getText();
		}
  
  //Confirm Text
		  public String verifyconfirmmessage()
		    {
		       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        
		       // wait.until(ExpectedConditions.visibilityOf(PaymentInfocheckout2));
		        return ConfirmText.getText();
		    }
		  
		  
		// Click Back Button and return URL
		    public String verifybackBtn() {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		        
		        wait.until(ExpectedConditions.elementToBeClickable(BackButton));
		        BackButton.click();
		        
		        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
		        
		        return driver.getCurrentUrl();
		    }
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
}
