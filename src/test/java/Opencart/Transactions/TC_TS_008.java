package Opencart.Transactions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_TS_008 extends BaseTest{
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	
	@Test
	public void ValidateThePageURLPageHeadingAndPageTitleOfYourTransactionsPage () {
		
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Transactions']")).click();
		
		String expectedHeading = "Account";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedHeading);
		
		String expectedTitle = "Your Transactions";
		Assert.assertEquals(driver.getTitle(), expectedTitle);
		
		String expectedUrl = "https://opencart.abstracta.us/index.php?route=account/transaction";
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
		
	}

}
