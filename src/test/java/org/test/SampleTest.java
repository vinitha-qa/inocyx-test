package org.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleTest {
//	Write a Selenium Java that:
//		Opens https://opensource-demo.orangehrmlive.com/
//		Enters username "Admin" and password "admin123"
//		Clicks Login
//		Verifies the dashboard is displayed (e.g., title or URL check)
//		Concepts Tested:
//		Element locating (By.id, By.name)
//		Clicks, sendKeys
//		Assertions or conditional validation
	
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	@Test
	public void testLogin() {
		
		WebElement usernameTxtBox = driver.findElement(By.name("username"));
		usernameTxtBox.sendKeys("Admin");
		
		WebElement passwordTxtBox = driver.findElement(By.name("password"));
		passwordTxtBox.sendKeys("admin123");
		
		WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		loginButton.click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlContains("dashboard"));
		
		String urlExpected = driver.getCurrentUrl();
		Assert.assertTrue(urlExpected.contains("dashboard"),"Url Should contains Dashboard");
		
		System.out.println("User Logged Successfully");
		

	}

}
