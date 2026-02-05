package Opencart.register;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_RF_008 extends BaseTest{
	@Test
	public void VerifyRegisteringAnAccountByExistingDetails() {
	
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()='Register']")).click();
	    driver.findElement(By.name("firstname")).sendKeys("Gyanashree");
        driver.findElement(By.name("lastname")).sendKeys("Patnaik");
        driver.findElement(By.id("input-email")).sendKeys("gyanashree.patnaik@gmail.com");
        driver.findElement(By.name("telephone")).sendKeys("9876545672");
        driver.findElement(By.name("password")).sendKeys("gyana@12345");
        driver.findElement(By.name("confirm")).sendKeys("gyana@12345");    
        driver.findElement(By.xpath("//input[@name='agree']")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
        
        String expectedWarningmessage = "Warning: E-Mail Address is already registered!";
        
        Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText().trim(), expectedWarningmessage);
		
		driver.quit();
		
	}

}
