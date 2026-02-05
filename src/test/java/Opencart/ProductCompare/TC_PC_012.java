package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_012 extends BaseTest{
	
	@Test
	public void ValidateTheProductComparisonPageWhenOnlyTwoProductsIsAddedToThePageForComparison () {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('43')\")]")).click();	
		driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('40')\")]")).click();		
	
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Desktops']"))).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();	
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Product Compare (2)']"))).isDisplayed());
	
		
	}

}
