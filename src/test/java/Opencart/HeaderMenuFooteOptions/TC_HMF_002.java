package Opencart.HeaderMenuFooteOptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_002 extends BaseTest{
	
	@Test
	public void ValidateCurrencyHeaderOptionIsDisplayedWithTheRequiredListOfCurrencies () {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Currency']")).isDisplayed());
		driver.findElement(By.xpath("//span[text()='Currency']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='dropdown-menu']//button[@name='EUR']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='dropdown-menu']//button[@name='GBP']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='dropdown-menu']//button[@name='USD']"))).isDisplayed());
	}

}
