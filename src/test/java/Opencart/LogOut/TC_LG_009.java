package Opencart.LogOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LG_009 extends BaseTest{
	
	@BeforeMethod
	public void LoginToApplication () {
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sona123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	}
	
	@Test
	public void VerifyTheBreadcrumbsHeadingTitleandURLOfLogOutPage() {
		
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Logout']")).click();
		
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='You have been logged off your account. It is now safe to leave the computer.']"))).isDisplayed();
       
        
        String expectedHeading = "Account";
        Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedHeading);
        
        
        String expectedTitle = "Account Logout";
        Assert.assertEquals(driver.getTitle(), expectedTitle);
        
        String expectedURL = "https://opencart.abstracta.us/index.php?route=account/logout";
        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
        
		
	}

}
