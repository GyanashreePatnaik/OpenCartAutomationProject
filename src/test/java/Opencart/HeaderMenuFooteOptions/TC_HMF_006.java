package Opencart.HeaderMenuFooteOptions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_006 extends BaseTest{
	
	@Test
	public void ValidateDeliveryInformationFooterlink () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Delivery Information']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Delivery Information']")).isDisplayed());
		
		
		
	}

}
