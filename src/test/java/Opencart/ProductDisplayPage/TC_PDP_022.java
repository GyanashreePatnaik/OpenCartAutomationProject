package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_022 extends BaseTest{
	

	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Apple Cinema 30\"");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']")).click();
	}
	
	@Test
	public void ValidateTheRewardPointsDisplayedInTheProductDisplayPage () {
		
		Assert.assertTrue(driver.findElement(By.xpath("//li[text()='Price in reward points: 400']")).isDisplayed());
	}
	
	
	

}
