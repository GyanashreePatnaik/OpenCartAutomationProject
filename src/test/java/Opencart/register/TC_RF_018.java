package Opencart.register;

import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;


public class TC_RF_018 extends BaseTest{
	WebDriver driver;
	
	@Test
public void verifyRegisteringAnAccountWithoutEnteringPasswordIntoPasswordConfirmField() {

	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()='Register']")).click();
    driver.findElement(By.name("firstname")).sendKeys("Gyanashree");
    driver.findElement(By.name("lastname")).sendKeys("Patanaik");
    driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
    driver.findElement(By.name("telephone")).sendKeys("abcd");
    driver.findElement(By.name("password")).sendKeys("gyan@12345");
    driver.findElement(By.xpath("//input[@name='agree']")).click();
    driver.findElement(By.xpath("//input[@value='Continue']")).click();
    
    String expectedWarning = "Password confirmation does not match password!"; 
   
    Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-confirm']/following-sibling::div")).getText() ,expectedWarning );
    
    driver.quit();
   
	
}

public String generateNewEmail() {
	
	return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
	
}

}