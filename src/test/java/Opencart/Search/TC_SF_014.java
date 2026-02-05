package Opencart.Search;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_014 extends BaseTest {
	
	public void VerifySearchTextboxandButton () {
	
	Assert.assertTrue(driver.findElement(By.name("search")).isDisplayed(), "Search textbox NOT displayed");
	
	Assert.assertTrue(driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).isDisplayed(), "Search button NOT displayed");
	
	}

	@Test
	public void ValidateSearchTextboxFieldAndTheButtonHavingSearchIconAreDisplayedOnAllThePageOfTheApplication () {
		

		VerifySearchTextboxandButton ();
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		VerifySearchTextboxandButton ();
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		VerifySearchTextboxandButton ();
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
		VerifySearchTextboxandButton (); 
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		VerifySearchTextboxandButton (); 
		
		
		    
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
        
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//aside[@id='column-right']//a[text()='My Account']"))).click();
		
		VerifySearchTextboxandButton (); 
		
	}
	
}
