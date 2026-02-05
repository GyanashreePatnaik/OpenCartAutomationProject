package Opencart.Login;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LF_015 extends BaseTest {
	
	@Test
	public void ValidateTheDifferentWaysOfNavigatingTotTheLoginPage () {
		
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    	driver.findElement(By.xpath("//a[text()='Register']")).click();
    	
    	driver.findElement(By.xpath("//a[text()='login page']")).click();
    	driver.navigate().back();
    	
    	driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Login']")).click();
    	driver.navigate().back();
 
	}

}
