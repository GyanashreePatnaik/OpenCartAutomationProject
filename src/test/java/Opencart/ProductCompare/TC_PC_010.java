package Opencart.ProductCompare;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_010 extends BaseTest{
	
	@Test
	public void ValidateTheBreadcrumbThatIsDisplayedOnTheProductComparePage () {
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();	
		driver.findElement(By.xpath("//a[text()='Product Compare (0)']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Product Comparison']")).isDisplayed());
		
		driver.findElement(By.xpath("//ul[@class=\"breadcrumb\"]//a[text()='Product Comparison']")).isDisplayed();
		driver.findElement(By.xpath("//i[@class='fa fa-home']")).isDisplayed();
		
		
		
	}

}
