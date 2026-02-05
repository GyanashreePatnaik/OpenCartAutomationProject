package Opencart.MyAccount;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_MA_006  extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidatePageURLPageHeadingAndPageTitleOfTheMyAccountPage () {
		
		String expectedHeading ="My Account";
		Assert.assertEquals(driver.findElement(By.xpath("//h2[text()='My Account']")).getText(),expectedHeading);
		
		String expectedTitle ="My Account";
		Assert.assertEquals(driver.getTitle(),expectedTitle);
		
		String expectedUrl ="https://opencart.abstracta.us/index.php?route=account/account";
		Assert.assertEquals(driver.getCurrentUrl(),expectedUrl);
			
	}

}
