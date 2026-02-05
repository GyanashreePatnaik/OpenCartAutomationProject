package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_003 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	}
	
	@Test
	public void ValidateLoggingIntoTheApplicationWithTheOldPasswordAfterResettingIt () {
		
		
		driver.findElement(By.id("input-email")).sendKeys("priya12@gmail.com");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	    
	    driver.findElement(By.id("input-email")).sendKeys("priya12@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("priya1234");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[contains(text(),'No match for E-Mail Address and/or Password')]")).isDisplayed(),
	    "User is able to login with old password after reset");
		
	}

}
