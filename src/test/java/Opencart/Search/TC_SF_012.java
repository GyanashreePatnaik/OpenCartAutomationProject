package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_012 extends BaseTest {
	
	@Test
	public void ValidateNavigatingToProductComparePageFromSearchResultspage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElement(By.name("search")).sendKeys("iMac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
        
        driver.findElement(By.xpath("//button[@data-original-title='Compare this Product']")).click();
        
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());
        
		
		
	}

}
