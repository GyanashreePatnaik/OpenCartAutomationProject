package Opencart.LogOut;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LG_002 extends BaseTest{
	@Test
	public void ValidateLoggingOutBySelectingLogoutOptionFromRightColumnOptions () {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Logout']"));
	}

}
