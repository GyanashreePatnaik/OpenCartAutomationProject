package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_001 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}
	@Test
	public void ValidateAddingTheProductForComparisionFromProductDisplayPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("search")).sendKeys("iMac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
	    driver.findElement(By.xpath("//a[text()='iMac']")).click();
	    driver.findElement(By.xpath("//button[@data-original-title='Compare this Product']")).click();
	    
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
	    
	    driver.findElement(By.xpath("//a[text()='product comparison']")).click();
	    
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Product Comparison']"))).isDisplayed());
	    
	    
		
		
	}

}
