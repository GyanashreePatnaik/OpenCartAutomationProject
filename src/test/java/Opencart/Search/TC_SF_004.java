package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_004 extends BaseTest{
	
	@Test
	public void ValidateSearchingForAProductAfterLoginToTheApplication (){
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search"))).isDisplayed();
		
		
		driver.findElement(By.name("search")).sendKeys("Samsung Galaxy Tab 10.1");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Search - Samsung Galaxy Tab 10.1']"))).isDisplayed());
		
		
		
	}
}
