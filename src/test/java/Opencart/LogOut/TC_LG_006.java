package Opencart.LogOut;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LG_006 extends BaseTest{
	@Test
	public void ValidateLogoutOptionIsNotDisplayedUnderRightColumnOptionsBeforeLoggingIn () {
		
       driver.findElement(By.xpath("//span[text()='My Account']")).click();
		
		boolean isLogoutDisplayed =
       driver.findElements(By.xpath("//aside[@id='column-right']//a[text()='Logout']")).size() > 0;

        Assert.assertFalse(isLogoutDisplayed, "Logout option is displayed before login");
		
	}

}
