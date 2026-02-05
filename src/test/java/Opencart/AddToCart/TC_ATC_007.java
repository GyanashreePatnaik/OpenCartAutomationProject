package Opencart.AddToCart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_ATC_007 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("MacBook");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='MacBook']")).click();
	}
	
	@Test
	public void ValidateNavigatingToShoppingCartPageFromTheSuccessMessage () {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		WebElement shoppingCartLink = wait.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//div[contains(@class,'alert-success')]//a[text()='shopping cart']")));

			shoppingCartLink.click();
			Assert.assertTrue(driver.findElement(By.xpath("//h1[contains(normalize-space(), 'Use Gift Certificate')]")).isDisplayed());
			
	}

}
