package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

public class Checkout1_Page extends TestBase
{
//object repository
	
	@FindBy(xpath="//span[text()='Checkout: Your Information']") private WebElement CheckoutTitle;
	@FindBy(xpath="//input[@id='first-name']") private WebElement Fname ;
	@FindBy(xpath="//input[@id='last-name']") private WebElement  Lname;
	@FindBy(xpath="//input[@id='postal-code']") private WebElement zipcode;
	
	@FindBy(xpath="//button[@id='cancel']") private WebElement cancelbtn;
	@FindBy(xpath="//input[@id='continue']") private WebElement Continue;

	
//Constructor 
			{ 
				PageFactory.initElements(driver, this);
			} 
			
// Verify Cart Title
		    public String verifycheckoutTitle()
		    {
		       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        
		       // wait.until(ExpectedConditions.visibilityOf(CheckoutTitle));
		        return CheckoutTitle.getText();
		    }
	
		    
 // Click Continue Shopping and return URL
		    public String verifycancelbtn() 
		    {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        
		        wait.until(ExpectedConditions.elementToBeClickable(cancelbtn));
		        
		        cancelbtn.click();
		        
		        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/cart.html"));
		        
		        return driver.getCurrentUrl();
		    }
		    
		    
		    
// adding user info & click on continue
		       
		    public String verifycontinueBtn() 
		    {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		        // WAIT FOR FIELDS FIRST (VERY IMPORTANT)
		        wait.until(ExpectedConditions.visibilityOf(Fname));

		        Fname.clear();
		        Fname.sendKeys("Pooja");

		        Lname.clear();
		        Lname.sendKeys("Kulkarni");

		        zipcode.clear();
		        zipcode.sendKeys("431605");

		        // WAIT + CLICK
		        wait.until(ExpectedConditions.elementToBeClickable(Continue));
		        Continue.click();

		        // 🔥 CRITICAL FIX → WAIT FOR URL INSTEAD OF ELEMENT
		        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

		        return driver.getCurrentUrl();
		    }
		        
		    
 }