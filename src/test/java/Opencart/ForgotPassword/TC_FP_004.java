package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_004 extends BaseTest{
	
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	}
	
	@Test
	public void ValidateResettingThePasswordForANonRegisteredAccount (){
		
		driver.findElement(By.id("input-email")).sendKeys("priya120@gmail.com");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).isDisplayed());
			
		
	}

}
