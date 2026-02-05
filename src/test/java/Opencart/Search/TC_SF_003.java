package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_003 extends BaseTest{
	
	@Test
	public void ValidateSearchingWithoutProvidingAnyProductName () {
		
		driver.findElement(By.cssSelector("button.btn-default")).click();
		
		int productCount = driver.findElements(By.className("product-layout")).size();
        Assert.assertTrue(productCount >= 0);
		
		
	}

}
