package Opencart.LogOut;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LG_003 extends BaseTest{
	@Test
	public void ValidateTheApplicationSessionStatusAfterLoggingAndClosingTheBrowserwithoutLoggingOut (){
		
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		driver.quit();
		
		driver = new ChromeDriver();
		driver.get("https://opencart.abstracta.us/");
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()= 'Login']")).isDisplayed());
		
		
	}

}
