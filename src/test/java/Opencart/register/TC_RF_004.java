
	package Opencart.register;

	import org.testng.Assert;
	import org.testng.annotations.Test;

	import java.util.Date;
	import Base.BaseTest;
	import org.openqa.selenium.By;

	public class TC_RF_004 extends BaseTest {
		
		

		@Test
		public void verifyRegisteringAnAccountBySayingYesNewsletter() {
			
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.xpath("//a[text()= 'Register']")).click();
			driver.findElement(By.name("firstname")).sendKeys("Sonal");
			driver.findElement(By.name("lastname")).sendKeys("Nayak");
			driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
			driver.findElement(By.name("telephone")).sendKeys("7896547652");
			driver.findElement(By.name("password")).sendKeys("sonal*098");
			driver.findElement(By.name("confirm")).sendKeys("sonal*098");
			driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='1']")).click();
			driver.findElement(By.name("agree")).click();
			driver.findElement(By.xpath("//input[@value='Continue']")).click();
			
			driver.findElement(By.xpath("//a[text()='Continue']")).click();
			driver.findElement(By.linkText("Newsletter")).click();
			driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='1']")).click();
			driver.findElement(By.xpath("//input[@value='Continue']")).click();
			
		    String expectedSucessmessage = "Success: Your newsletter subscription has been successfully updated!";
			Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText(),expectedSucessmessage);

		}

	     public String generateNewEmail() {
			
			return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
		}
		
		}


