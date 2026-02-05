package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_005 extends BaseTest{
	
	@Test
	public void ValidateSubmittingTheContactFormInContactUsPageByProvidingAllTheDetails () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='list-unstyled']//a[text()='Contact Us']")))
                .click();

		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Rani Roy");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("rani123@gmail.com");
		driver.findElement(By.xpath("//textarea[@id='input-enquiry']")).sendKeys("I received an used Product");
		
		 WebElement submit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Submit']")));
	       
	       
	        ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView(true);", submit);
	        
	        
	        submit.click();
		
	}

}
