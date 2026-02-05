package Opencart.Transactions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_TS_004 extends BaseTest{
	@Test
	public void ValidateNavigatingToYourTransactionsPageBySelectingTheOptionFromRightColumnOptionsBeforeLogin () {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Transactions']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='Returning Customer']")).isDisplayed());
		
		
		
		
	}

}
