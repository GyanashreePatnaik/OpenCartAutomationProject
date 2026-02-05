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

public class TC_WL_012 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateTheMyWishListPageWhenThreeProductsAreAddedToIt () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.findElement(By.xpath("//ul[@class='list-unstyled']//a[text()='Wish List (%s)']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='Account']")).isDisplayed());
		
		WebElement product1 = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//a[contains(@href,'product_id=41')]")));
		Assert.assertTrue(product1.isDisplayed());
			        
		WebElement product2 = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//a[contains(@href,'product_id=42')]")));
		Assert.assertTrue(product2.isDisplayed());        
		
		
		WebElement product3 = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//a[contains(@href,'product_id=43')]")));
		Assert.assertTrue(product3.isDisplayed());
		
	}

}
