package Opencart.GiftCertificate;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_GC_001 extends BaseTest{
	
	@Test
	public void ValidateNavigatingToPurchaseAGiftCertificatePage () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Gift Certificates']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='row']//h1[text()='Account']")).isDisplayed());
	}

}
