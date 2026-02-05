package Opencart.ChangePassword;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CP_006 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

		 driver.findElement(By.xpath("//span[text()='My Account']")).click();
	        driver.findElement(By.xpath("//a[text()='Login']")).click();

	        driver.findElement(By.id("input-email")).sendKeys("neha.sharma@gmail.com");
	        driver.findElement(By.id("input-password")).sendKeys("neha12345");
	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	    }
	
	@Test
	public void ValidateAllThePasswordFieldsInTheChangePasswordPageAreMarkedAsMandatory () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Password']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@for='input-password']"))).isDisplayed());
		Assert.assertTrue(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//label[@for='input-confirm']")))
	            .isDisplayed(),
	            "Red asterisk is not displayed for Confirm Password field"
	        );
		
	}

}
