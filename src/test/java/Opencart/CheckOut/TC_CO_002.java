package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_002 extends BaseTest{

	@Test
	public void ValidateNavigatingToCheckoutPageFromShoppingCartPage () {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Search
	    driver.findElement(By.name("search")).sendKeys("iMac");
	    driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg")).click();

	    // Click iMac (JS click avoids ElementNotInteractable)
	    WebElement iMacLink = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//a[normalize-space()='iMac']")));
	    js.executeScript("arguments[0].click();", iMacLink);

	    // Ensure product page loaded
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[normalize-space()='iMac']")));

	    // Add to cart (product page button)
	    WebElement addToCartBtn = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.id("button-cart")));
	    js.executeScript("arguments[0].click();", addToCartBtn);

	    // Shopping cart link from success message
	    WebElement shoppingCartLink = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[contains(@class,'alert-success')]//a[contains(text(),'shopping cart')]")));

	    shoppingCartLink.click();
	    
	    WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,\"pull-right\")]//a[text()='Checkout']")));
	    js.executeScript("arguments[0].click();", checkout);
	}


}
