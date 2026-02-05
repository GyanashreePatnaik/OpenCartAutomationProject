package Opencart.HeaderMenuFooteOptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_004 extends BaseTest{
	
	@Test
	public void ValidateTheMenuOptions () {
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Show All Desktops']"))).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Laptops & Notebooks']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Show All Laptops & Notebooks']"))).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Components']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Show All Components']"))).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='MP3 Players']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Show All MP3 Players']"))).isDisplayed());
		
		
	}

}
