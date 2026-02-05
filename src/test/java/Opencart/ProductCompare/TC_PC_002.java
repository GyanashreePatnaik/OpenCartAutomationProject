package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_002 extends BaseTest{
	
	@Test
	public void ValidateAddingTheProductForComparisionFromListViewOfSearchResultspage() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("search")).sendKeys("Mac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
	    
	    driver.findElement(By.xpath("//button[@id='list-view']")).click();
	    
	    driver.findElement(By.xpath("//a[text()='iMac']")).click();
	    driver.findElement(By.xpath("//button[@data-original-title='Compare this Product']")).click();
	    
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
	    
	    driver.findElement(By.xpath("//a[text()='product comparison']")).click();
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Product Comparison']"))).isDisplayed());
	    
	    
	    
	}

}
