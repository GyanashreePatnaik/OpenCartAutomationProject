package Opencart.HeaderMenuFooteOptions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_007 extends BaseTest{
	
	@Test
	public void ValidatePrivacyPolicyFooterlink () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Privacy Policy']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Privacy Policy']")).isDisplayed());
		
		
		
	}

}
