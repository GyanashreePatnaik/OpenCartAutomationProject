package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_014 extends BaseTest{
	
	@Test
	public void ValidateRemovingTheProductsFromTheProductComparisonPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Assert.assertTrue(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[text()='Featured']"))).isDisplayed());
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('40')\")]")).click();		
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success') and contains(.,'product comparison')]"))).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();	
		driver.findElement(By.xpath("//a[text()='Product Compare (1)']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Product Comparison']")).isDisplayed());
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Remove']"))).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
		
		
		
		
		
		
		
		
		
	}
	
	

}
