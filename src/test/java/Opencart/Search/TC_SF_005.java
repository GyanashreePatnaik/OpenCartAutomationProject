package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_005 extends BaseTest{

	@Test
	public void ValidateSearchingByProvidingASearchCriteriaWhichResultsInMulitpleProducts () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Showing 1 to 4 of 4 (1 Pages)']")).isDisplayed());
		
		
		
	}
}
