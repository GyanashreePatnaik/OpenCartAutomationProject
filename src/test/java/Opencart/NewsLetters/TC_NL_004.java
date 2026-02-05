package Opencart.NewsLetters;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_NL_004 extends BaseTest{
	
	@Test
	public void ValidateNavigatingToNewsletterPageBySelectingTheOptionUsingNewsletterFooterOptionBeforeLogin () {
		
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.xpath("//footer//div[@class='row']//a[text()='Newsletter']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='Returning Customer']")).isDisplayed());
		
	}

}
