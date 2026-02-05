package Opencart.ProductDisplayPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_014 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Apple Cinema 30\"");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']")).click();
	}
	
	@Test
	public void ValidateAddingTheProductToWishListFromTheProductDisplayPage () {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(By.xpath("//button[contains(@onclick,\"wishlist.add('42')\")]")).click();
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
		
	}
	
}
