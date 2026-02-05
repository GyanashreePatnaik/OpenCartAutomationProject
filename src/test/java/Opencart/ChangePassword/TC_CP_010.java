package Opencart.ChangePassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CP_010 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

		 driver.findElement(By.xpath("//span[text()='My Account']")).click();
	        driver.findElement(By.xpath("//a[text()='Login']")).click();

	        driver.findElement(By.id("input-email")).sendKeys("neha.sharma@gmail.com");
	        driver.findElement(By.id("input-password")).sendKeys("neha12345");
	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	    }
	
	@Test
	public void ValidatePageHeadingPageTitleAndPageURLInTheChangePasswordPage () {
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Password']")).click();
		
		String expectedHeading = "Password";
		Assert.assertEquals(driver.findElement(By.xpath("//legend[text()='Password']")).getText(),expectedHeading);
		
		String expectedTitle = "Change Password";
		Assert.assertEquals(driver.getTitle(),expectedTitle);
		
		String expectedUrl = "https://opencart.abstracta.us/index.php?route=account/password";
		Assert.assertEquals(driver.getCurrentUrl(),expectedUrl);
		
	}

}
