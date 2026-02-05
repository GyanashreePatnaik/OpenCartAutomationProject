package Opencart.ChangePassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CP_008 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

		 driver.findElement(By.xpath("//span[text()='My Account']")).click();
	        driver.findElement(By.xpath("//a[text()='Login']")).click();

	        driver.findElement(By.id("input-email")).sendKeys("neha.sharma@gmail.com");
	        driver.findElement(By.id("input-password")).sendKeys("neha12345");
	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	    }
	
	@Test
	public void ValidateBackButtonInTheChangePasswordPage () {
		
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Password']")).click();
		driver.findElement(By.xpath("//div[@class='pull-left']//a[text()='Back']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed());
		
		
		
		
		
	}

}
