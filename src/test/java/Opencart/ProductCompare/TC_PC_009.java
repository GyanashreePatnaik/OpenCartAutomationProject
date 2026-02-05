package Opencart.ProductCompare;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_009 extends BaseTest{
	
	@Test
	public void ValidateTheWorkingOfContinueButtonOnTheProductComparePage () {
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();	
		driver.findElement(By.xpath("//a[text()='Product Compare (0)']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Product Comparison']")).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		
	}
	
	

}
