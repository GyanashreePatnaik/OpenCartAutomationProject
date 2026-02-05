package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_009 extends BaseTest{
	
	@Test
	public void ValidateSearchBySelectingTheCategoryOfProduct () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("search")).sendKeys("iMac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		driver.findElement(By.xpath("//select/option[@value='27']")).click();
		
		driver.findElement(By.id("button-search")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='iMac']"))).isDisplayed());
		
		
		
		
	}

}
