package com.ita.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Simple Selenium tests for Temperature Converter Web Application
 * Requirements: 
 * 1. Convert 100°C to 212°F
 * 2. Convert 212°F to 100°C
 */
public class TemperatureConverterSimpleTest {
    
    public static void main(String[] args) {
        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Test Case 1: Convert 100°C to 212°F
            System.out.println("=== Test Case 1: Convert 100°C to 212°F ===");
            driver.get("http://localhost:8080");
            
            WebElement conversionTypeSelect = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("conversionType"))
            );
            Select conversionSelect = new Select(conversionTypeSelect);
            conversionSelect.selectByValue("celsiusToFahrenheit");
            
            WebElement temperatureInput = driver.findElement(By.id("temperature"));
            temperatureInput.clear();
            temperatureInput.sendKeys("100");
            
            WebElement submitButton = driver.findElement(By.id("convertButton"));
            submitButton.click();
            
            wait.until(ExpectedConditions.titleContains("Resultado"));
            String pageSource = driver.getPageSource();
            
            if (pageSource.contains("100.00°C = 212.00°F")) {
                System.out.println("✓ PASS: 100°C correctly converted to 212°F");
            } else {
                System.out.println("✗ FAIL: Conversion result not correct");
                System.out.println("Page content: " + pageSource);
            }
            
            // Test Case 2: Convert 212°F to 100°C  
            System.out.println("\n=== Test Case 2: Convert 212°F to 100°C ===");
            driver.get("http://localhost:8080");
            
            conversionTypeSelect = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("conversionType"))
            );
            conversionSelect = new Select(conversionTypeSelect);
            conversionSelect.selectByValue("fahrenheitToCelsius");
            
            temperatureInput = driver.findElement(By.id("temperature"));
            temperatureInput.clear();
            temperatureInput.sendKeys("212");
            
            submitButton = driver.findElement(By.id("convertButton"));
            submitButton.click();
            
            wait.until(ExpectedConditions.titleContains("Resultado"));
            pageSource = driver.getPageSource();
            
            if (pageSource.contains("212.00°F = 100.00°C")) {
                System.out.println("✓ PASS: 212°F correctly converted to 100°C");
            } else {
                System.out.println("✗ FAIL: Conversion result not correct");
                System.out.println("Page content: " + pageSource);
            }
            
            System.out.println("\n=== All Tests Completed ===");
            
        } catch (Exception e) {
            System.out.println("Test failed with error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}