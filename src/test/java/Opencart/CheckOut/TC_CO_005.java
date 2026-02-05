package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_005 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateCheckoutAsSignedInUserByUsingAnExistingAddressDuringCheckout () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.findElement(By.xpath("//span[text()='Checkout']")).click();
		
	    WebElement ContinueBtn =
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@value='Continue']")));
	    
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'});", ContinueBtn);

	    
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].click();", ContinueBtn);

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@name='agree']"))).click();

	    WebElement ContinueBtnn =
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='buttons clearfix']//input[@id='button-shipping-address']")));
	    

	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'});", ContinueBtnn);
	    
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].click();", ContinueBtnn);
	}

}
