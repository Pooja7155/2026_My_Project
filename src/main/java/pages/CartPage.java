package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import base.TestBase;

public class CartPage extends TestBase

{
//object repsoitory
	
	@FindBy(xpath="//span[text()=\"Your Cart\"]") private WebElement Title ;
	@FindBy(xpath="//button[@id='continue-shopping']") private WebElement continueShopping  ;
	@FindBy(xpath="//button[@id='checkout']") private WebElement checkoutbtn ;
	
	
	
//Constructor 
		{ 
			PageFactory.initElements(driver, this);
		} 
		
// Verify Cart Title
	 public String verifycartTitle()
	  {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        wait.until(ExpectedConditions.visibilityOf(Title));
	        return Title.getText();
	  }

	// Click Continue Shopping and return URL
	    public String verifycontinuebtn() 
	    {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        wait.until(ExpectedConditions.elementToBeClickable(continueShopping));
	        
	        continueShopping.click();
	        
	        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
	        
	        return driver.getCurrentUrl();
	    }

	  
  //Click Checkout button and return URL  
	    
	    public String verifycheckoutBtn()
	    {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // 🔥 WAIT FOR CART PAGE FIRST
	        wait.until(ExpectedConditions.visibilityOf(Title));

	        wait.until(ExpectedConditions.elementToBeClickable(checkoutbtn));
	        checkoutbtn.click();

	        // 🔥 WAIT FOR NEXT PAGE
	        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

	        return driver.getCurrentUrl();
	    }
}
