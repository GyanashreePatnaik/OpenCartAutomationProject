package Opencart.ProductDisplayPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_006 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='iMac']")).click();
	}
	
	@Test
	public void ValidateTheNegativeQuantityOrzeroQuantityOrNullQuantityShouldNotBeAllowedInTheProductDisplayPage (){	
		
		
	WebElement qty = driver.findElement(By.name("quantity"));
	int value = Integer.parseInt(qty.getAttribute("value"));

	Assert.assertTrue(value >= 1);
	
	}
}
