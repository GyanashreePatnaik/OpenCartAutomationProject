package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_008 extends BaseTest{
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	}
	
	@Test
	public void ValidateEMailAddressFieldOnTheForgottenPasswordPageIsMarkedAsMandatory () {
		
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//label[@for='input-email']")).isDisplayed());
			
		
	}

}
