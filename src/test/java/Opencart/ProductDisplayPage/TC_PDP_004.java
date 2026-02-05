package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_004 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
	}
	
	@Test
	public void ValidateThePriceOfTheProductWithAndWithoutTaxIsDisplayedInTheProductDisplayPage () {
		
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='$122.00']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[text()='Ex Tax: $100.00']")).isDisplayed());
		
		
	}
	
	

}
