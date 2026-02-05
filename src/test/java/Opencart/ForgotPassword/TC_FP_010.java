package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_010 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	}
	
	@Test
	public void ValidatePageHeadingPageURLandPageTitleOfTheForgetPasswordpage () {
		
		
		 String expectedHeading = "Account";
	     Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedHeading);
	     
	     String expectedTitle = "Forgot Your Password?";
	     Assert.assertEquals(driver.getTitle(), expectedTitle);
	     
	     String expectedURL = "https://opencart.abstracta.us/index.php?route=account/forgotten";
	     Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
	        
	        
	}

}
