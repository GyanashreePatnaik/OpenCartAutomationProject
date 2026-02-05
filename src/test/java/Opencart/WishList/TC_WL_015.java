package Opencart.WishList;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_WL_015 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	
	@Test
	public void ValidateAddingTheProductToCartFromTheMyWishListPage() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Open Wishlist
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//a[contains(text(),'Wish List')]")
	    )).click();

	    // Assert Wishlist page
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//h2[normalize-space()='My Wish List']")
	    ));

	    // Assert product exists
	    WebElement product = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//a[contains(@href,'product_id=42')]")
	        )
	    );
	    Assert.assertTrue(product.isDisplayed());

	    // Click Add to Cart from Wishlist
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//button[contains(@onclick,\"cart.add('42')\")]")
	    )).click();

	    // Optional: assert success message
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector("div.alert-success")
	        )).getText().contains("Success")
	    );
	}

		
		
	}


