package Opencart.WishList;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_WL_003  extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateAddingTheProductToWishListFromTheProductsDisplayedInTheCategoryOrSubCategoryPage (){
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		
		WebElement DesktopMenu = driver.findElement(By.xpath("//a[text()='Desktops']"));
		action.moveToElement(DesktopMenu).perform();
		
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='col-sm-3']//a[normalize-space()='Mac (1)']"))).click();
		
		driver.findElement(By.xpath("//button[contains(@onclick,\"wishlist.add('41')\")]")).click();
		Assert.assertTrue(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(@class,'alert-success') and contains(.,'Success')]"))).isDisplayed());
		
		
	}
	
	

}
