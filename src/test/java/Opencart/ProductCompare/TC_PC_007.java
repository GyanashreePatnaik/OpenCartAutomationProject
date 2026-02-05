package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_007 extends BaseTest{
	
	@Test
	public void ValidateAddingTheProductForComparisionFromFeaturedSectionOnHomePage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('40')\")]")).click();		
		
		 Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
		
	}

}
