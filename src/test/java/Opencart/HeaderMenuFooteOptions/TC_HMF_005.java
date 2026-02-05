package Opencart.HeaderMenuFooteOptions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_005 extends BaseTest{
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateAboutUsFooterlink () {
		
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='About Us']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='About Us']")).isDisplayed());
		
		
		
	}

}
