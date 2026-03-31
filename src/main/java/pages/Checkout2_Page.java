package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

public class Checkout2_Page extends TestBase
{

	@FindBy (xpath="//span[text()='Checkout: Overview']") private WebElement Titleofcheckout2;
	@FindBy (xpath="//button[@id='cancel']") private WebElement Cancelcheckout2;
	@FindBy (xpath="//button[@id='finish']") private WebElement Finishcheckout2;
	@FindBy (xpath="//div[text()='Payment Information:']") private WebElement PaymentInfocheckout2;
	
	
//Constructor 
	{ 
		PageFactory.initElements(driver, this);
	} 
	
	
// Verify Cart Title
	public String verifycheckoutTitle()
	{
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(Titleofcheckout2));
	    return Titleofcheckout2.getText();
	}
	
 // Click Cancel Shopping and return URL
       public String verifycancelbtn2() 
       {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        wait.until(ExpectedConditions.elementToBeClickable(Cancelcheckout2));
        
        Cancelcheckout2.click();
        
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
        
        return driver.getCurrentUrl();
    }
	
       
 // Click Finish Shopping and return URL
	    public String verifyFinishBtn()
	    {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        
	        wait.until(ExpectedConditions.elementToBeClickable(Finishcheckout2));
	        Finishcheckout2.click();
	        
	        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-complete.html"));
	        
	        return driver.getCurrentUrl();
	    }
	    
	    
// Check Paymemt info message	    
	    public String verifyInfomsg()
	    {
	       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	       // wait.until(ExpectedConditions.visibilityOf(PaymentInfocheckout2));
	        return PaymentInfocheckout2.getText();
	    }
	
	
	
}
