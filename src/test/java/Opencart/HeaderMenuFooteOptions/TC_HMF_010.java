package Opencart.HeaderMenuFooteOptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_010 extends BaseTest{
	
	@Test
	public void ValidateTheBreadcrumbOfAllTheFooterOptionPages () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='About Us']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='About Us']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Delivery Information']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Delivery Information']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Privacy Policy']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Privacy Policy']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Terms & Conditions']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Terms & Conditions']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Brands']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Brand']"))).isDisplayed());
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		
		
	}

}
