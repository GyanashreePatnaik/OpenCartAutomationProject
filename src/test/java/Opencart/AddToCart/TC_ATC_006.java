package Opencart.AddToCart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_ATC_006 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}
	@Test
	public void ValidateAddingTheProductToCartFromProductComparisonPage () {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    driver.findElement(By.xpath("//a[text()='Desktops']")).click();
	    driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();

	    driver.findElement(
	        By.xpath("//button[contains(@onclick,\"compare.add('40')\")]")
	    ).click();

	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//a[contains(text(),'Product Compare')]")
	    )).click();

	    Assert.assertTrue(
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[text()='Product Comparison']")
	        )).isDisplayed()
	    );

	    // ✅ FIXED LINE
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//input[@value='Add to Cart']")
	    )).click();
	

        
		
	}

 }

 