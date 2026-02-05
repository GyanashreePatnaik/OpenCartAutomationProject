package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_007 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
	}
	
	
	@Test
	public void ValidateTheDescriptionOfTheProductInTheProductDisplayPage () {
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[contains(text(),'Just when you thought iMac had everything')]")).isDisplayed());
		
		
		
		
		
		
		
		
	}

}
