package PracticedemoQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demopractise{
WebDriver driver;
@BeforeTest
public void urlLaunch()
{
 driver =new ChromeDriver();
driver.get("https://www.saucedemo.com/inventory.html");
driver.manage().window().maximize();
driver.findElement(By.id("user-name")).sendKeys("standard_user");
driver.findElement(By.id("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();
driver.switchTo().alert().accept();
}
@Test
public void Selectelements()
{
driver.findElement(By.className("inventory")).click();
driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
}

}
