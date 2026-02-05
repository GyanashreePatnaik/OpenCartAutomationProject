package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_011 extends BaseTest {
	
	@Test
	public void ValidateListAndGridViewsWhenOnlyOneProductIsDisplayedInTheSearchResults () {
		
		driver.findElement(By.name("search")).sendKeys("iMac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
        
        driver.findElement(By.id("list-view")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
        
        driver.findElement(By.id("grid-view")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
		
	}

}
