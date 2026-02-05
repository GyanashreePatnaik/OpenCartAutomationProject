package Opencart.NewsLetters;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_NL_009 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidatTthePageURLPageHeadingAndPageTitleOfNewsletterSubscriptionPage () {
		
		driver.findElement(By.xpath("//footer//div[@class='row']//a[text()='Newsletter']")).click();
		
		String expectedHeading = "Account";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedHeading);
		
		String expectedTitle = "Newsletter Subscription";
		Assert.assertEquals(driver.getTitle(), expectedTitle);
		
		String expectedUrl = "https://opencart.abstracta.us/index.php?route=account/newsletter";
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
		
		
		
	}

}
