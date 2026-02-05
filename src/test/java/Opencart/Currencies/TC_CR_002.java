package Opencart.Currencies;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CR_002 extends BaseTest{
	
	@Test
	public void ValidatTheCompleteFunctionalityOfTheApplicationBySelectingPoundSterlingCurrency () {
		
		driver.findElement(By.xpath("//span[text()='Currency']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='dropdown-menu']//button[@name='GBP']")).isDisplayed());
	}

}
