package Opencart.HeaderMenuFooteOptions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_008 extends BaseTest{
	
	@Test
	public void ValidateTermsConditionsFooterln (){
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Terms & Conditions']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Terms & Conditions']")).isDisplayed());
		
		
		
		
	}

}
