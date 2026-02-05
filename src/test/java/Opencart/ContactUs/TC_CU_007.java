package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_007 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateSubmittingTheContactFormInContactUsPageByProvidingAllTheDetailsAfterLogin () {
		
		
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
