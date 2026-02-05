package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_007 extends BaseTest{
	
	@Test
	public void ValidateRightColumnOptionsAreDisplayedInTheResetYourPasswordPage () {
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
	    Assert.assertTrue(driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Forgotten Password']")).isDisplayed());
		
		
		
		
	}

}


