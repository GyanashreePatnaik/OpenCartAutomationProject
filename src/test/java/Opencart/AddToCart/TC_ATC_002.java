package Opencart.AddToCart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_ATC_002 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}
	
	@Test
	public void ValidatAaddingTheProductToCartFromWishListPage () {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(By.xpath("//span[text()='Wish List (3)']")).click();
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"cart.add('41')\") and contains(@data-original-title,'Add to Cart')]\r\n"
				+ "")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success') and contains(text(),'Success: You have added ')]"))).isDisplayed());

	}
	
	

}
