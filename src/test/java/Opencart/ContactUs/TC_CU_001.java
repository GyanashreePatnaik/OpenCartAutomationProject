package Opencart.ContactUs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CU_001 extends BaseTest {

    @Test
    public void ValidateNavigatingToContactUsPageFromHeaderOptions() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Contact Us from header
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'route=information/contact')]")))
                .click();

        // Validate Contact Us page heading
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@id='content']//h1[text()='Contact Us']")))
                        .isDisplayed(),
                "Contact Us page is not displayed"
        );
    }
}
