package Opencart.GiftCertificate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_GC_006 extends BaseTest{
	
	@Test
	public void ValidateTheBreadcrumbOfPurchaseAGiftCertificatePage () {
			
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Gift Certificates']")).click();
	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Gift Certificate']"))).isDisplayed());
	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Account']"))).isDisplayed());
	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
	
		
	}

}
