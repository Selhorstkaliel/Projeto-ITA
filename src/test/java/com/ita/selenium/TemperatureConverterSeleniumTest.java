package com.ita.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Selenium tests for Temperature Converter Web Application
 * 
 * Test Cases:
 * 1. Convert 100°C to 212°F
 * 2. Convert 212°F to 100°C
 */
public class TemperatureConverterSeleniumTest {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";
    
    @BeforeAll
    public static void setupClass() {
        // Don't use WebDriverManager in CI environment
        // Assume ChromeDriver is available in PATH
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
    }
    
    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Run in headless mode for CI/CD
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Navigate to the application
        driver.get(BASE_URL);
    }
    
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Test Case 1: Convert 100°C to 212°F
     * Expected result: 212°F
     */
    @Test
    public void testCelsiusToFahrenheitConversion() {
        System.out.println("Starting test: Convert 100°C to 212°F");
        
        // Wait for page to load and find form elements
        WebElement conversionTypeSelect = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("conversionType"))
        );
        WebElement temperatureInput = driver.findElement(By.id("temperature"));
        WebElement submitButton = driver.findElement(By.id("convertButton"));
        
        // Select "Celsius to Fahrenheit" from dropdown
        Select conversionSelect = new Select(conversionTypeSelect);
        conversionSelect.selectByValue("celsiusToFahrenheit");
        
        // Enter temperature value: 100
        temperatureInput.clear();
        temperatureInput.sendKeys("100");
        
        // Submit the form
        submitButton.click();
        
        // Wait for result page and verify the conversion
        wait.until(ExpectedConditions.titleContains("Resultado"));
        
        // Check if the result contains the expected value (212°F)
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("100.00°C = 212.00°F"), 
                  "The conversion result should show 100.00°C = 212.00°F");
        
        System.out.println("✓ Test passed: 100°C successfully converted to 212°F");
    }
    
    /**
     * Test Case 2: Convert 212°F to 100°C
     * Expected result: 100°C
     */
    @Test
    public void testFahrenheitToCelsiusConversion() {
        System.out.println("Starting test: Convert 212°F to 100°C");
        
        // Wait for page to load and find form elements
        WebElement conversionTypeSelect = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("conversionType"))
        );
        WebElement temperatureInput = driver.findElement(By.id("temperature"));
        WebElement submitButton = driver.findElement(By.id("convertButton"));
        
        // Select "Fahrenheit to Celsius" from dropdown
        Select conversionSelect = new Select(conversionTypeSelect);
        conversionSelect.selectByValue("fahrenheitToCelsius");
        
        // Enter temperature value: 212
        temperatureInput.clear();
        temperatureInput.sendKeys("212");
        
        // Submit the form
        submitButton.click();
        
        // Wait for result page and verify the conversion
        wait.until(ExpectedConditions.titleContains("Resultado"));
        
        // Check if the result contains the expected value (100°C)
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("212.00°F = 100.00°C"), 
                  "The conversion result should show 212.00°F = 100.00°C");
        
        System.out.println("✓ Test passed: 212°F successfully converted to 100°C");
    }
    
    /**
     * Test Case 3: Verify form validation - empty conversion type
     */
    @Test
    public void testEmptyConversionTypeValidation() {
        System.out.println("Starting test: Verify form validation for empty conversion type");
        
        // Wait for page to load and find form elements
        WebElement temperatureInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("temperature"))
        );
        WebElement submitButton = driver.findElement(By.id("convertButton"));
        
        // Enter temperature value without selecting conversion type
        temperatureInput.clear();
        temperatureInput.sendKeys("100");
        
        // Submit the form
        submitButton.click();
        
        // Wait for error page and verify error message
        wait.until(ExpectedConditions.titleContains("Erro"));
        
        // Check if error message is displayed
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Tipo de conversão não foi selecionado"), 
                  "Should display error for missing conversion type");
        
        System.out.println("✓ Test passed: Form validation working correctly for empty conversion type");
    }
    
    /**
     * Test Case 4: Verify form validation - empty temperature value
     */
    @Test
    public void testEmptyTemperatureValidation() {
        System.out.println("Starting test: Verify form validation for empty temperature");
        
        // Wait for page to load and find form elements
        WebElement conversionTypeSelect = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("conversionType"))
        );
        WebElement submitButton = driver.findElement(By.id("convertButton"));
        
        // Select conversion type without entering temperature
        Select conversionSelect = new Select(conversionTypeSelect);
        conversionSelect.selectByValue("celsiusToFahrenheit");
        
        // Submit the form
        submitButton.click();
        
        // Wait for error page and verify error message
        wait.until(ExpectedConditions.titleContains("Erro"));
        
        // Check if error message is displayed
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Valor da temperatura não foi fornecido"), 
                  "Should display error for missing temperature value");
        
        System.out.println("✓ Test passed: Form validation working correctly for empty temperature");
    }
}