package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_006 extends BaseTest{
	
	@Test
	public void ValidateBreadcrumbOfCheckoutPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.findElement(By.xpath("//button[contains(@onclick,\"cart.add('43')\")]//span[text()='Add to Cart']")).click();
		driver.findElement(By.xpath("//span[text()='Checkout']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Checkout']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Shopping Cart']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
	}

}
