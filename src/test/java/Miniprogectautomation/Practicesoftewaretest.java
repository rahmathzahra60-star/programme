package Miniprogectautomation;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Practicesoftewaretest {
WebDriver driver;
Actions act=new Actions(driver);
@Parameters("browser")
@BeforeTest
public void BrowserSetup(String browser)
{
	
   if (browser.equalsIgnoreCase("Chrome")) 
   {  
	   driver=new ChromeDriver();
   }
  else if(browser.equalsIgnoreCase("edge"))
   {  
	   
	 driver=new EdgeDriver();
   }
   else if(browser.equalsIgnoreCase("firefox"))
   { 
	  driver=new FirefoxDriver();
   }
   else
   
	   System.out.println("Lunch the browsers");  
   
   driver.navigate().to("https://practicesoftwaretesting.com/");
}@AfterTest
public void Quit()
{
	 driver.quit();
}


}
