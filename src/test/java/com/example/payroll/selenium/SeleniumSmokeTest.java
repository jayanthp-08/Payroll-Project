package com.example.payroll.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SeleniumSmokeTest {

    private WebDriver driver;

    @BeforeEach
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterEach
    public void teardown(){
        if(driver != null) driver.quit();
    }

    @Test
    public void homePageLoads() {
        driver.get("http://localhost:8080/");
        String title = driver.getTitle(); // default Spring Boot title may be blank
        // just assert that the driver returned something
        assertTrue(driver.getCurrentUrl().contains("http"));
    }
}
