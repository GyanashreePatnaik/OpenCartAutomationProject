package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_009 extends BaseTest{
	
	@Test
	public void ValidateThePageURLPageHeadingAndPageTitleOfContactUsPage () {
	
		
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='list-unstyled']//a[text()='Contact Us']")))
                .click();
	String expectedHeading = "Contact Us";
	Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Contact Us']")).getText(), expectedHeading);
	
	String expectedTitle = "Contact Us";
	Assert.assertEquals(driver.getTitle(), expectedTitle);
	
	String expectedUrl = "https://opencart.abstracta.us/index.php?route=information/contact";
	Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
	
	}

}
