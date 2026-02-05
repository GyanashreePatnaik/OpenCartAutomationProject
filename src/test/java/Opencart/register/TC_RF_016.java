package Opencart.register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_RF_016 extends BaseTest {
	
	WebDriver driver;
	
	
	@Test
	public void VerifyPrivacyPolicyCheckBoxOptionisNotSelectedByDefaultWhileRegisteringAnAccount(){
			
			
			
			
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.xpath("//a[text()= 'Register']")).click();
            Assert.assertFalse(driver.findElement(By.name("agree")).isSelected());
            
            driver.quit();
            
	}

	
	
}
	