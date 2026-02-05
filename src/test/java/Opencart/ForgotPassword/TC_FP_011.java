package Opencart.ForgotPassword;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_FP_011 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
    driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	}
	
	@Test
	public void ValidateBreadcrumbOfTheForgottenPasswordPage () {
		
		driver.findElements(By.xpath("//ul[contains(@class,'breadcrumbs')]//li"));

		Assert.assertTrue(driver.findElement(By.xpath("//i[@class='fa fa-home']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Account']")).isDisplayed());		
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Forgotten Password']")).isDisplayed());
		
		
	}

}
