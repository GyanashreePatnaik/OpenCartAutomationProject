package Opencart.register;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;

public class TC_RF_006 extends BaseTest {
	
	@Test
	public void verifyNavigatingToRegisterAccountPageByMultipleWays() {
		
		driver.findElement(By.className("dropdown")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Register']")).isDisplayed());
		
		driver.findElement(By.className("dropdown")).click();
		driver.findElement(By.xpath("//a[text() = 'Login']")).click();
		driver.findElement(By.xpath("//a[@class= 'btn btn-primary'  and  text()='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Register']")).isDisplayed());
		
		driver.findElement(By.className("dropdown")).click();
		driver.findElement(By.xpath("//a[text() = 'Login']")).click();
		driver.findElement(By.xpath("//a[@class= 'list-group-item'  and  text()='Register']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Register']")).isDisplayed());
		
		
		driver.quit();
	}

}
