package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_001 extends BaseTest {
	
	@Test
	public void ValidateSearchingWithAnExistingProductName () {
		
		driver.findElement(By.name("search")).sendKeys("Samsung Galaxy Tab 10.1");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Search - Samsung Galaxy Tab 10.1']"))).isDisplayed());
		
		
	}

}
