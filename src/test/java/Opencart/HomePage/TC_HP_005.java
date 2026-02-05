package Opencart.HomePage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HP_005 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateFourFeaturedProductsShouldBeDisplayedInTheHomePage () {
		
		driver.findElement(By.xpath("//i[@class='fa fa-home']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed());
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='caption']//a[text()='MacBook']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='caption']//a[text()='iPhone']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='caption']//a[text()='Apple Cinema 30\"']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='caption']//a[text()='Canon EOS 5D']")).isDisplayed());
		
	}

}
