package Opencart.Currencies;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CR_003 extends BaseTest{
	
	@Test
	public void ValidateTheCompleteFunctionalityOfTheApplicationBySelectingUSDollarCurrency () {
		
		driver.findElement(By.xpath("//span[text()='Currency']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='dropdown-menu']//button[@name='USD']")).isDisplayed());
		
	}
	
	

}
