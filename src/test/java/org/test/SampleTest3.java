package org.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleTest3 {
//	Task:
//	Go to https://the-internet.herokuapp.com/dynamic_loading/1
//		Click Start
//		Wait until the text “Hello World!” appears
//		Print it
//		Concepts Tested:
//		WebDriverWait, ExpectedConditions
//		Synchronization handling
	
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	@Test
	public void testLogin() {
		
		WebElement startButton = driver.findElement(By.xpath("//button[text()='Start']"));
		startButton.click();
		
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.textToBe(By.xpath("//h4[text()='Hello World!']"), "Hello World!"));
		WebElement hellotext = driver.findElement(By.xpath("//h4[text()='Hello World!']"));
		
		System.out.println(hellotext.getText());
		

	}

}
