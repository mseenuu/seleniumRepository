package testscript;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import utilities.WaitUtility;

public class Base {
	
	public WebDriver driver;
	
	@BeforeMethod(alwaysRun=true)
	@Parameters("browser")
	
	public void browserInitialization(String browser)throws Exception {
		
		if(browser.equalsIgnoreCase("chrome")) {
			//to open chrome browser
			 driver = new ChromeDriver();
			
		}else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}else{
			throw new Exception("invalid");
			
		}
		
		
		driver.get("https://groceryapp.uniqassosiates.com/admin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
		//WaitUtility.implictiWait();
		
		driver.manage().window().maximize();
		
		
	}
	
	@AfterMethod(alwaysRun=true)
	
	public void browserQuitAndClose() {
		//driver.close(); // to close the browser current window
				driver.quit();
		
	}

	

}


