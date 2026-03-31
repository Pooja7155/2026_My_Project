package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import base.TestBase;
import utility.HandleDropDownList;

public class Inventory_Page2 extends TestBase

{

	@FindBy(xpath="//a[contains(@class,'shopping_cart_link')]") private WebElement addtoShoppingcart; 
	//@FindBy(xpath="//span[contains(@class,'shopping_cart_badge')]") private WebElement CartCount; 
	
	@FindBy(css=".shopping_cart_badge")private WebElement CartCount;
	@FindBy(xpath="//select[@class='product_sort_container']") private WebElement SortContainer; 
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']") private WebElement Saucebagpack ; 
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bike-light']") private WebElement backlight ; 
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']") private WebElement Tshirt ;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-fleece-jacket']") private WebElement FleeShirt ; 
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-onesie']") private WebElement OneSize ; 
	@FindBy(xpath="//button[@id='add-to-cart-test.allthethings()-t-shirt-(red)']") private WebElement RedTshirt ; 
	
	//remove //button[@id='remove-sauce-labs-onesie'] 
	@FindBy(xpath="//button[@id='remove-sauce-labs-backpack']") private WebElement Removebackpack ;
	@FindBy(xpath="//button[@id='remove-sauce-labs-bike-light']") private WebElement Removebacklight ; 
	@FindBy(xpath="//button[@id='remove-sauce-labs-onesie']") private WebElement RemoveOneSize ; 
	@FindBy(xpath="//button[@id='remove-test.allthethings()-t-shirt-(red)']") private WebElement RemoveRedTshirt ; 
	@FindBy(xpath="//span[@class='title']") private WebElement ProductLable ; 
	@FindBy(xpath="//a[@href='https://twitter.com/saucelabs']") private WebElement twitterlogo ;
	@FindBy(xpath="//button[@id='react-burger-menu-btn']") private WebElement expandbtn ; 
	@FindBy(xpath="//button[@id='react-burger-cross-btn']") private WebElement closeexpand ; 
	
	//Constructor public Inventory_Page2() 
	{ 
		PageFactory.initElements(driver, this);
	} 
	
	
	public String productLable() 
	{
		return ProductLable.getText(); 
	} 
	
	public boolean twitterlogo() 
	{ 
		return twitterlogo.isDisplayed(); 
	}
	
	public boolean expandbtn() 
	{ 
		expandbtn.click();
	   return true; 
	}
	
	//expandbtn.isDisplayed(); }
	
	/*public boolean closeexpand() *
	 *  { expandbtn.click(); * closeexpand.click(); 
	 *  * return true ; 
	 *  * //closeexpand.isDisplayed() } */
	
	public String add6products()
	
	{
	
	
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // Wait for inventory page
    wait.until(ExpectedConditions.visibilityOf(ProductLable));

    HandleDropDownList.handleSelectClass(SortContainer, "Price (low to high)");

    // Click products
    Saucebagpack.click();
    backlight.click();
    Tshirt.click();
    FleeShirt.click();
    OneSize.click();
    RedTshirt.click();

    // 🔥 WAIT UNTIL BADGE EXISTS (NOT visibility of old reference)
    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector(".shopping_cart_badge"), 0));

    // 🔥 NOW FETCH TEXT
    return driver.findElement(By.cssSelector(".shopping_cart_badge")).getText();
	
	
	} 
	
	/*public String remove2products() 
	
	{ /*
	add6products(); 
	Thread.sleep(3000);
	Removebackpack.click(); 
	Removebacklight.click();
	
	return CartCount.getText(); 
	
	
	
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // Wait for inventory page
    wait.until(ExpectedConditions.visibilityOf(ProductLable));

    HandleDropDownList.handleSelectClass(SortContainer, "Price (low to high)");

    // Click products
    Removebackpack.click();
    Removebacklight.click();
    //Tshirt.click();
    //FleeShirt.click();
    //OneSize.click();
    //RedTshirt.click();

    // 🔥 WAIT UNTIL BADGE EXISTS (NOT visibility of old reference)
    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector(".shopping_cart_badge"), 0));

    // 🔥 NOW FETCH TEXT
    return driver.findElement(By.cssSelector(".shopping_cart_badge")).getText();
	
	
	}
	*/
	
     public String clickoncartcount()
	
	{ 
		addtoShoppingcart.click(); 
	    return driver.getCurrentUrl(); 
	    }
	
	
	

	
}


	
	
	
	
	
