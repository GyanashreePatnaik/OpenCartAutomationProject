package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_003 extends BaseTest{
	
	@Test
   public void ValidateNavigatingToCheckoutPageUsingShoppingCartHeaderOption () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		 
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.findElement(By.xpath("//button[contains(@onclick,\"cart.add('43')\")]//span[text()='Add to Cart']")).click();
		driver.findElement(By.xpath("//span[text()='Shopping Cart']")).click();
		
		WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,\"pull-right\")]//a[text()='Checkout']")));
	    js.executeScript("arguments[0].click();", checkout);
		
		
	}
}
