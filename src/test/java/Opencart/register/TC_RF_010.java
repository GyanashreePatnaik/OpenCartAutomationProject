package Opencart.register;

import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_RF_010 extends BaseTest{
	
	
	WebDriver driver;
	
	@AfterMethod
	public void teardown() {
		
		driver.quit();
		
	}
	@Test
	public void verifyRegisteringAnAccountByProvidingInvalidTelephone() {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.name("firstname")).sendKeys("Gyanashree");
        driver.findElement(By.name("lastname")).sendKeys("Patanaik");
        driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
        driver.findElement(By.name("telephone")).sendKeys("abcd");
        driver.findElement(By.name("password")).sendKeys("gyan@12345");
        driver.findElement(By.name("confirm")).sendKeys("gyan@12345");
        driver.findElement(By.xpath("//input[@name='agree']")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
        
        String expectedWarning = "Telephone number does not appear to be valid";
        
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id= 'input-telephone']/following-sibling::div")).getText(),expectedWarning);
		
	}

	 public String generateNewEmail() {
			
			return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
		}
}
