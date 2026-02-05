package Opencart.register;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;


public class TC_RF_017 extends BaseTest{
	
	@Test
	public void VerifyThePasswordTextMustBeToggledWhileRegisteringAnAccount() {
	
	
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()='Register']")).click();
    
    Assert.assertEquals(driver.findElement(By.name("password")).getAttribute("type"), "password");
    Assert.assertEquals(driver.findElement(By.name("confirm")).getAttribute("type"), "password");
    
    driver.quit();
    
}
	
	
  }
