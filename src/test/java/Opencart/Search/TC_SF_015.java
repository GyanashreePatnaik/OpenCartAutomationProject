package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_015 extends BaseTest{
	
	@Test
	public void ValidateBreadcrumbOfTheSearchPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//ul[@class='breadcrumb']"));
		
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Search']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//i[@class='fa fa-home']")).isDisplayed());
	
	}

}
