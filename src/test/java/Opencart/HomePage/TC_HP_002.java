package Opencart.HomePage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HP_002 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
          
    }
	
	@Test
	public void ValidateNavigatingToHomePageFromOrderSuccessPage () {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

	    driver.findElement(By.xpath("//span[text()='Shopping Cart']")).click();

	    WebElement checkoutBtn = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//a[text()='Checkout']"))
	    );

	    // scroll into view
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'});", checkoutBtn);

	    // JS click
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].click();", checkoutBtn);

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
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='pull-right']//input[@value='Continue']")));
	    

	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'});", ContinueBtnn);
	    
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].click();", ContinueBtnn);
	    // ✅ Verify Order Success page
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[contains(text(),'Your order has been placed')]")))
	        .isDisplayed()
	    );

	    // ✅ Click Home from breadcrumb
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//ul[@class='breadcrumb']//a[contains(@href,'common/home')]")))
	        .click();

	    // ✅ Verify Home page
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[@id='logo']//img")))
	        .isDisplayed()
	    );
	}
}
