package Opencart.register;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;


public class TC_RF_012 extends BaseTest {
	
	@Test
	public void VerifyPlaceholderTextFieldInRegisterAccountpage() {
		
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()='Register']")).click();
	    
	    String expectedFirstnameholder = "First Name";
	    Assert.assertEquals(driver.findElement(By.id("input-firstname")).getAttribute("placeholder") ,expectedFirstnameholder);
	    
	    
	    String expectedLastnameholder = "Last Name";
	   Assert.assertEquals(driver.findElement(By.id("input-lastname")).getAttribute("placeholder"), expectedLastnameholder);
	   
	   String expectedEmailholder = "E-Mail";
	   Assert.assertEquals(driver.findElement(By.id("input-email")).getAttribute("placeholder"), expectedEmailholder);
	   
	   String expectedTelephoneholder = "Telephone";
	   Assert.assertEquals(driver.findElement(By.id("input-telephone")).getAttribute("placeholder"), expectedTelephoneholder);
	   
	   String expectedPasswordholder = "Password";
	   Assert.assertEquals(driver.findElement(By.id("input-password")).getAttribute("placeholder"), expectedPasswordholder);
	   
	   String expectedPasswordConfirmholder = "Password Confirm";
	   Assert.assertEquals(driver.findElement(By.id("input-confirm")).getAttribute("placeholder"), expectedPasswordConfirmholder);
	   
	    driver.quit();
	    
		
		
		
		
}

}
