package com.universite.gestion.cucumber;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    public HomePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void ouvrir() {
        driver.get(baseUrl);
    }

    public void ajouter(String nom, String email) {
        driver.findElement(By.id("nom")).sendKeys(nom);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("ajouter")).click();
    }

    public List<String> noms() {
        return driver.findElements(By.cssSelector("li.etudiant")).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public String message() {
        return driver.findElement(By.id("message")).getText();
    }
}
