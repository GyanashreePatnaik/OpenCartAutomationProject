package Opencart.HeaderMenuFooteOptions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_009 extends BaseTest{
	
	@Test
	public void ValidateBrandsFooterlink () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Brands']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Find Your Favorite Brand']")).isDisplayed());
		
		
		
	}

}
