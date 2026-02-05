package Opencart.ProductDisplayPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_005  extends BaseTest{
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
	}
	
	@Test
	public void ValidateTheDefaultQuanityForTheProductIsDisplayedAs1InTheProductDisplayPageWhenThereIsNoMinimumQuantitySetForTheProduct () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Assert.assertTrue(
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='quantity' and @value='1']"))).isDisplayed());
		
		
		
		
	}
	
	

}
