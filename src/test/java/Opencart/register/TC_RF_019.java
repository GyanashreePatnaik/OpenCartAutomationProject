package Opencart.register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;



public class TC_RF_019 extends BaseTest {
	 WebDriver driver;
	 
 
	 @Test
	public void VerifyTheBreadcrumbsHeadingTitleOfRegisterAccountPage() {
		
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()='Register']")).click();
    
    Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Register']")).isDisplayed());
    
    String expectedHeading = "Account";
    	Assert.assertEquals(driver.findElement(By.xpath("//div[@id=\"content\"]/h1")).getText(), expectedHeading);
    	
    	String expectedURL = "https://opencart.abstracta.us/index.php?route=account/register";
    Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
  
    String expectedTitle ="Register Account";
    Assert.assertEquals(driver.getTitle(), expectedTitle);

    
    

}
}

