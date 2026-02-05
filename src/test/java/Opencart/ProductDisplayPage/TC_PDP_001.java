package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_001 extends BaseTest{
	@Test
	public void ValidateTheThumbnailsOfTheProductDisplayedInTheProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("iMac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//img[@data-pagespeed-url-hash='2148205578']")).isDisplayed());
		
	}

}
