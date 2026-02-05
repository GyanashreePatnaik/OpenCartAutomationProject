package Opencart.Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_LF_014 extends BaseTest {

    @Test
    public void ValidateUserIsAbleToNavigateToDifferentPagesFromLoginPage() {

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    	driver.findElement(By.xpath("//a[text()='Login']")).click();
 
    	Actions actions = new Actions(driver);
    	
    	wait.until(ExpectedConditions.elementToBeClickable(
    	        By.xpath("//aside[@id='column-right']//a[text()='Register']")
    	)).click();

    	wait.until(ExpectedConditions.visibilityOfElementLocated(
    	        By.xpath("//h1[text()='Account']")
    	));
    	
        driver.navigate().back();

    	driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Forgotten Password']")).click();
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Enter the e-mail address associated with your account')]")));
    driver.navigate().back();
    
   
    actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(
    	       By.xpath("//a[text()='Laptops & Notebooks']")))).perform();

    	wait.until(ExpectedConditions.elementToBeClickable(
    	    By.xpath("//a[text()='Show All Laptops & Notebooks']"))).click();
    driver.navigate().back();
    
    
    actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(
 	       By.xpath("//a[text()='Desktops']")))).perform();

 	wait.until(ExpectedConditions.elementToBeClickable(
 	    By.xpath("//a[text()='Show All Desktops']"))).click();
    driver.navigate().back();
 
	
    actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(
   	       By.xpath("//a[text()='Components']")))).perform();

   	wait.until(ExpectedConditions.elementToBeClickable(
   	    By.xpath("//a[text()='Show All Components']"))).click();
      driver.navigate().back();
     
       
      actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(
      	       By.xpath("//a[text()='Tablets']")))).perform();

      wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Tablets']"))).click();
      driver.navigate().back();
      
        
    }
}
