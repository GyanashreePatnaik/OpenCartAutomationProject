package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_016 extends BaseTest{
	
	@Test
	public void ValidatePageTitlePageHeadingAndPageURLOfTheProductComparisonPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Assert.assertTrue(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[text()='Featured']"))).isDisplayed());
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"compare.add('40')\")]")).click();		
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();	
		driver.findElement(By.xpath("//a[text()='Product Compare (1)']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//strong[text()='Product Details']")).isDisplayed());
		
		String expectedHeading ="Product Comparison";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Product Comparison']")).getText(),expectedHeading);
		
		String expectedTitle ="Product Comparison";
		Assert.assertEquals(driver.getTitle(),expectedTitle);
		
		String expectedURL="https://opencart.abstracta.us/index.php?route=product/compare";
		Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
		
		
		
		
	}

}
