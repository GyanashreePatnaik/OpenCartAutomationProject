package Opencart.MyAccount;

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

public class TC_MA_001 extends BaseTest {

    WebDriverWait wait;

    @BeforeMethod
    public void LoginToApplication() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
                .sendKeys("sona.rani@gmail.com");

        driver.findElement(By.id("input-password"))
                .sendKeys("sona123");

        driver.findElement(By.xpath("//input[@value='Login']")).click();

        // Verify login success
        wait.until(ExpectedConditions.titleContains("My Account"));
    }

    @Test
    public void ValidateNavigatingToMyAccountPageFromTheOrderSuccessPage() {

        // Add product to cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@onclick,'cart.add')]"))).click();

        // Open cart dropdown and click Checkout
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Checkout']"))).click();

        wait.until(ExpectedConditions.urlContains("checkout"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // -------- Billing Address Continue --------
        WebElement billingContinue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='button-payment-address']")));
        js.executeScript("arguments[0].click();", billingContinue);

        // -------- Shipping Address Continue --------
        WebElement shippingAddressContinue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='button-shipping-address']")));
        js.executeScript("arguments[0].click();", shippingAddressContinue);

        // -------- Shipping Method Continue --------
        WebElement shippingMethodContinue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='button-shipping-method']")));
        js.executeScript("arguments[0].click();", shippingMethodContinue);

        // -------- Payment Method --------
        WebElement termsCheckbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@name='agree']")));
        js.executeScript("arguments[0].click();", termsCheckbox);

        WebElement paymentContinue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='button-payment-method']")));
        js.executeScript("arguments[0].click();", paymentContinue);

        // -------- Confirm Order --------
        WebElement confirmOrder = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='button-confirm']")));
        js.executeScript("arguments[0].click();", confirmOrder);

        // -------- Order Success Page --------
        wait.until(ExpectedConditions.urlContains("success"));

        // Navigate to My Account from success page
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='My Account']")).click();

        // Assertion
        Assert.assertTrue(driver.getTitle().contains("My Account"),
                "User is not navigated to My Account page");
    }
}
