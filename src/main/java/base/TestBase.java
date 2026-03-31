package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility.ExtentReportManager;
import utility.ReadData;

public class TestBase

{
	
	public ExtentReports report=ExtentReportManager.getReportInstance();
	public ExtentTest logger;
	
	public static WebDriver driver; 
    public void initialization() throws InterruptedException, IOException
    {
    	//cross browswer testing-config-readdata from file
    	String Browser = ReadData.readPropertyFile("Browser");

    	if (Browser.equals("chrome")) 
    	{
    	    WebDriverManager.chromedriver().setup();
    	    //driver = new ChromeDriver();
    	    
    	    
    	 ChromeOptions options = new ChromeOptions();

    	 // 🔥 create fresh clean session (MOST IMPORTANT)
    	 options.addArguments("--incognito");

    	 // disable popups
    	 options.addArguments("--disable-notifications");
    	 options.addArguments("--disable-infobars");
    	 options.addArguments("--disable-extensions");

    	 Map<String, Object> prefs = new HashMap<>();
    	 prefs.put("credentials_enable_service", false);
    	 prefs.put("profile.password_manager_enabled", false);

    	 options.setExperimentalOption("prefs", prefs);

    	 driver = new ChromeDriver(options);
    	} 
    	else if (Browser.equals("firefox")) 
    	{
    	    WebDriverManager.firefoxdriver().setup();
    	    driver = new FirefoxDriver();
    	} 
    	else if (Browser.equals("edge")) 
    	{
    	    WebDriverManager.edgedriver().setup();
    	    driver = new EdgeDriver();
    	}

    	driver.manage().window().maximize();
    	driver.get(ReadData.readPropertyFile("URL"));
    	driver.manage().deleteAllCookies();
    	//Thread.sleep(4000);

    
    }
}
