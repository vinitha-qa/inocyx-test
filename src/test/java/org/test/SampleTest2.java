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

public class SampleTest2 {
//	Task:
//		Visit https://demoqa.com/menu/
//		Hover over “Main Item 2”
//		Click on “SUB SUB List » Sub Sub Item 2”
//		Concepts Tested:
//		Actions class
//		Mouse hover and click chaining
	
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://demoqa.com/menu/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}
	@AfterMethod
	public void tearDown() {
//		driver.quit();
	}
	@Test
	public void testLogin() {
		
		WebElement mainitem2 = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
		Actions ac=new Actions(driver);
		ac.moveToElement(mainitem2).perform();
		
		WebElement sublistMenu = driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		ac.moveToElement(sublistMenu).perform();
		
		WebElement sublistMenu2 = driver.findElement(By.xpath("//a[text()='Sub Sub Item 2']"));
		ac.moveToElement(sublistMenu2).perform();
				
		System.out.println("Action perfomed Successfully");
		

	}

}
