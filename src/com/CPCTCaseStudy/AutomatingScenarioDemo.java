package com.CPCTCaseStudy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utility.Helper;

public class AutomatingScenarioDemo {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@BeforeTest
	public void setUp() {
		driver = Helper.startBrowser("chrome");
		wait = new WebDriverWait(driver,Duration.ofSeconds(25));
		
	}
	
	@Test
	public void automateGoogleMapsScenario() {
		driver.get("https://www.google.com/maps/");

        dismissConsentIfPresent();
        
        
        
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("searchboxinput")));
        searchBox.clear();
        searchBox.sendKeys("Wankhede Stadium");
        
        
        WebElement searchBtn = driver.findElement(By.id("searchbox-searchbutton"));
        searchBtn.click();

        wait.until(ExpectedConditions.or(ExpectedConditions.titleContains("Wankhede Stadium"),

        ExpectedConditions.presenceOfElementLocated(By.xpath("//h1//*[contains(text(),'Wankhede Stadium')]"))));

        

		
	}
	
	
	
	
	
	
	

@AfterTest(alwaysRun = true)
    public void teardown() {
        driver.quit();
    }

}
