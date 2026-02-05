package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_007 extends BaseTest{
	
	@Test
	public void ValidateThePageHeadingTitleAndUrlOFCheckoutPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.findElement(By.xpath("//button[contains(@onclick,\"cart.add('43')\")]//span[text()='Add to Cart']")).click();
		driver.findElement(By.xpath("//span[text()='Checkout']")).click();
		
		String expectedHeading ="Checkout";
		Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Checkout']"))).getText(),expectedHeading);
		
		String expectedTitle ="Checkout";
		Assert.assertEquals(driver.getTitle(),expectedTitle);
		
		String expectedURL ="https://opencart.abstracta.us/index.php?route=checkout/checkout";
		Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
		
	}

}
