package PracticedemoQA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class QApractice {
WebDriver driver;
@BeforeMethod
public void LunchUrl()
{
driver=new FirefoxDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.navigate().to("https://practicetestautomation.com/practice-test-login/");

}
@Test
public void LoacateElements()
{
driver.findElement(By.id("username")).sendKeys("student");
driver.findElement(By.id("password")).sendKeys("Password123");
driver.findElement(By.id("submit")).click();
String currentURL=driver.getTitle();
//Hard Assert
Assert.assertTrue(currentURL.contains("Logged In Successfully"),"Invalid credential");
System.out.println("LOGING SUCSSESFULLY");
//Soft assert
SoftAssert softassert=new SoftAssert();
String URl=driver.getCurrentUrl();
softassert.assertEquals(URl, false);
}
@AfterTest
public void Quit()
{
	driver.quit();
}
}
