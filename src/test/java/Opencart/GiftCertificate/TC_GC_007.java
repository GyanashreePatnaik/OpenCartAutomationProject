package Opencart.GiftCertificate;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_GC_007 extends BaseTest{
	
	@Test
	public void ValidateThePageURLPageHeadingAndPageTitleOfPurchaseAGiftCertificatePage () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Gift Certificates']")).click();
		String expectedHeading = "Account";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedHeading);
		
		String expectedTitle = "Purchase a Gift Certificate";
		Assert.assertEquals(driver.getTitle(), expectedTitle);
		
		String expectedUrl = "https://opencart.abstracta.us/index.php?route=account/voucher";
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
		
		
	}

}
