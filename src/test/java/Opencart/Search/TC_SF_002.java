package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_002 extends BaseTest{
	
	@Test
	public void ValidateSearchingWithANonExistingProductName () {
		
		driver.findElement(By.name("search")).sendKeys("FireBolt-smartwatch");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		int productCount = driver.findElements(By.className("product-layout")).size();
        Assert.assertTrue(productCount == 0);
		
	}

}
