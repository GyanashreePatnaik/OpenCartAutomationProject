package Opencart.ProductDisplayPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_020 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}

	@Test
	public void ValidateNavigatingToTheProductDisplayPageByUsingTheProductImageInTheCartButtonToggleBox() {
	
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='container']//button[@data-loading-text='Loading...']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='dropdown-menu pull-right']//img[@alt='iMac']"))).click();
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='iMac']"))).isDisplayed());
	       
		
		
		
}

}



