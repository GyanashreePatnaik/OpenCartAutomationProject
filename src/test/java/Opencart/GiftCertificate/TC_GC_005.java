package Opencart.GiftCertificate;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_GC_005 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	
	@Test
	public void ValidatePurchasingAGiftCertificateByProvidingAllTheFieldsAfterLogin () {
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Gift Certificates']")).click();
		driver.findElement(By.xpath("//input[@id='input-to-name']")).sendKeys("Vicky");
		driver.findElement(By.xpath("//input[@id='input-to-email']")).sendKeys("vicky.123@gmail.com");
		driver.findElement(By.xpath("//input[@id='input-from-name']")).sendKeys("Sona");
		driver.findElement(By.xpath("//input[@id='input-from-email']")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.xpath("//input[@value='8']")).click();
		driver.findElement(By.xpath("//div[@class='col-sm-10']//textarea[@id='input-message']")).sendKeys("Happy Birthday Love!");
		driver.findElement(By.xpath("//div[@class='col-sm-10']//input[@id='input-amount']")).sendKeys("$300");
		driver.findElement(By.xpath("//div[@class='pull-right']//input[@name='agree']")).click();
		driver.findElement(By.xpath("//div[@class='pull-right']//input[@value='Continue']")).click();
					
		
	}

}
