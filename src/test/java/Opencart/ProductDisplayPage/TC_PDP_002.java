package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_002 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
	}
	
	@Test
	public void ValidateThatProductNameBrandAndProductCodeAreDisplayedInTheProductDisplayPage () {
		
		
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='iMac']")).isDisplayed());
		
		Assert.assertTrue(driver.findElement(By.xpath("//a[(text()='Apple')]")).isDisplayed());
		
		
		Assert.assertTrue(driver.findElement(By.xpath("//li[text()='Product Code: Product 14']")).isDisplayed());
		
		
	}

}
