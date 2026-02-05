package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_008 extends BaseTest{
	
	@Test
	public void ValidateSearchUsingTheTextFromTheProductDescription () {
		
		driver.findElement(By.name("search")).sendKeys("iMac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		driver.findElement(By.xpath("//label[@class='checkbox-inline']")).click();
		driver.findElement(By.id("button-search")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
		
		
		
	}

}
