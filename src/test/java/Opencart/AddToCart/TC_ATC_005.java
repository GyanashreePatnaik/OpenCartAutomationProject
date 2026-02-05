package Opencart.AddToCart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_ATC_005 extends BaseTest{
	
	@Test
	public void ValidateAddingTheProductToCartFromTheProductsDisplayedInIheFeaturedSectionOfHomePag() {

		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed());
		driver.findElement(
			    By.xpath("//button[@onclick=\"cart.add('40');\"]//span[text()='Add to Cart']")
			).click();

		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success') and contains(text(),'Success: You have added ')]"))).isDisplayed());	
		
}
}