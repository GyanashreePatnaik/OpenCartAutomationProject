package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_003 extends BaseTest{
	
	@Test
	public void ValidateWhetherTheRequiredDetailsAndFieldsAreDisplayedInTheContactUsPage () {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//ul[@class='list-unstyled']//a[text()='Contact Us']")))
	                .click();

	        Assert.assertTrue(
	                wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[@id='content']//h1[text()='Contact Us']")))
	                        .isDisplayed(),
	                "Contact Us page is not displayed");
	        
	        Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Our Location']")).isDisplayed());
	        Assert.assertTrue(driver.findElement(By.xpath("//form//legend[text()='Contact Us']")).isDisplayed());
	       
	}
	
	
	

}
