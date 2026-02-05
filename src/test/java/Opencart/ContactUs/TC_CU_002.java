package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_002 extends BaseTest{
	
	@Test
	public void ValidateNavigatingToContactUsPageFromFooterOptions () {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Click Contact Us from header
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//ul[@class='list-unstyled']//a[text()='Contact Us']")))
	                .click();

	        // Validate Contact Us page heading
	        Assert.assertTrue(
	                wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[@id='content']//h1[text()='Contact Us']")))
	                        .isDisplayed(),
	                "Contact Us page is not displayed");
	}

}
