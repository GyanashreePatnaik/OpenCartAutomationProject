package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_008 extends BaseTest{
	
	@Test
	public void ValidateTheBreadcrumbOfContactUsPage () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='list-unstyled']//a[text()='Contact Us']")))
                .click();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//a[text()='Contact Us']"))).isDisplayed());
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='breadcrumb']//i[@class='fa fa-home']"))).isDisplayed());
		
		
	}
	
	

}
