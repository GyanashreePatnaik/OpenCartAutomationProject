package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_006 extends BaseTest{
	
	@Test
	public void ValidateAddingTheProductForComparisionFromRelatedProductSectionOnProductDisplayPage ()
	{	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("search")).sendKeys("Mac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
	   
	    driver.findElement(By.xpath("//a[text()='iMac']")).click();
	    
	    Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Related Products']")).isDisplayed());		
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Apple Cinema 30\"']"))).isDisplayed());
	    
	    driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('42')\")]")).click();
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());

	    
	}
	
	
	
	

}
