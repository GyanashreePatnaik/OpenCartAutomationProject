package Opencart.ChangePassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CP_009 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

		 driver.findElement(By.xpath("//span[text()='My Account']")).click();
	        driver.findElement(By.xpath("//a[text()='Login']")).click();

	        driver.findElement(By.id("input-email")).sendKeys("neha.sharma@gmail.com");
	        driver.findElement(By.id("input-password")).sendKeys("neha12345");
	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	    }
	
	@Test
	public void ValidateBreadcrumbInTheChangePasswordPage () {
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Password']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Change Password']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Account']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']")).isDisplayed());
		
		
	}

}
