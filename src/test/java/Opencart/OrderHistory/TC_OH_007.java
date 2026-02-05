package Opencart.OrderHistory;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_OH_007 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateContinueButtonInTheOrderHistoryPage () {
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Order History']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Account']")).isDisplayed());
		
		driver.findElement(By.xpath("//div[@class='pull-right']//a[text()=\"Continue\"]")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed());
		
		
		
	}

}
