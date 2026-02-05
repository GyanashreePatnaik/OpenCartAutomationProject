package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_013 extends BaseTest {

	@Test
	public void ValidateUserIsAbleToSortTheProductsDisplayedInTheSearchResults() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    
	    driver.findElement(By.name("search")).sendKeys("Mac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();

	
	    Select sort1 = new Select(driver.findElement(By.id("input-sort")));
	    sort1.selectByVisibleText("Name (A - Z)");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//option[text()='Name (A - Z)']")));

	    
	    Select sort2 =new Select(driver.findElement(By.id("input-sort")));
	    		sort2.selectByVisibleText("Price (Low > High)");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//option[text()='Price (Low > High)']")));

	    
	    Select sort3 = new Select(driver.findElement(By.id("input-sort")));
	    		sort3.selectByVisibleText("Price (High > Low)");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//option[text()='Price (High > Low)']")));
	    
	    Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Air']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Pro']")).isDisplayed());


	    
	}
	
}
