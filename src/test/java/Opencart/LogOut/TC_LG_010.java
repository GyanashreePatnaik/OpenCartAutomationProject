package Opencart.LogOut;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils;

public class TC_LG_010 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}
	
	
	@Test
	public void ValidateTheUIOfTheLogoutOptionAndTheAccountLogoutPage () throws IOException {
		
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Logout']")).click();
		
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='You have been logged off your account. It is now safe to leave the computer.']"))).isDisplayed();
       
		TakesScreenshot ts = (TakesScreenshot)driver;
		File srcScreenshot = ts.getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(srcScreenshot, new File(System.getProperty("user.dir")+"\\Screenshot\\actualLogoutPageUI.png"));
	    
	    Assert.assertTrue(CommonUtils.compareTwoScreenshots(System.getProperty("user.dir")+"\\Screenshot\\expectedLogoutPageUI.png", System.getProperty("user.dir")+"\\Screenshot\\actualLogoutPageUI.png")); 
	    
	}
}
