package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LF_016 extends BaseTest{
	

	@Test
	public void VerifyTheBreadcrumbsHeadingTitleandURLOfLoginPage() {

		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
    	    driver.findElement(By.xpath("//a[text()='Login']")).click();
 
    	    Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Login']")).isDisplayed());
	    
    	    String expectedHeading = "Returning Customer";
    	    String actualHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Returning Customer']"))).getText();
        	Assert.assertEquals(actualHeading , expectedHeading);
        	
        	
        	String expectedTitle = "Account Login";
        	Assert.assertEquals(driver.getTitle(), expectedTitle);
        	
        	
        	String expectedURL = "https://opencart.abstracta.us/index.php?route=account/login";
        	Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
        	
        	
        	
	}
}