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

public class TC_WL_005 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	@Test
	public void ValidateNavigatingToMyWishListPageUsingTheWishListLinkInTheSuccessMessage (){
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("search")).sendKeys("iMac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
        driver.findElement(By.xpath("//button[contains(@onclick,\"wishlist.add('41')\")]")).click();
		Assert.assertTrue(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(@class,'alert-success') and contains(.,'Success')]"))).isDisplayed());
		
		WebElement wishlistLink = wait.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//div[contains(@class,'alert-success')]//a[contains(@href,'wishlist')]")
			    )
			);
			wishlistLink.click();

		
	}

}
