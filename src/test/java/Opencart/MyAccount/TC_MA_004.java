package Opencart.MyAccount;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_MA_004 extends BaseTest {

    WebDriverWait wait;

    @BeforeMethod
    public void LoginToApplication() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='My Account']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Login']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("input-email"))).sendKeys("sona.rani@gmail.com");

        driver.findElement(By.id("input-password"))
                .sendKeys("sona123");

        driver.findElement(By.xpath("//input[@value='Login']")).click();

        // Login validation
        wait.until(ExpectedConditions.titleContains("My Account"));
    }

    @Test
    public void ValidateNavigatingToMyAccountPageUsingMyAccountOptionInSiteMapPage() {

        // Click Site Map
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Site Map']"))).click();

        // Click My Account in Site Map
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='content']//a[text()='My Account']"))).click();

        // Assertion
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[text()='My Account']"))).isDisplayed(),
                "My Account page is not displayed");
    }
}
