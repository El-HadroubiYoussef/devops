package com.universite.gestion.cucumber;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Soit;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class UiSteps {
    private WebDriver driver;
    private HomePage homePage;
    public String nomAjoute;

    private String baseUrl() {
        return System.getProperty("app.baseUrl", "http://localhost:8080");
    }

    @Before("@ui or @smoke")
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        String headless = System.getProperty("headless", "true");
        if ("true".equalsIgnoreCase(headless)) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1280,900");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        homePage = new HomePage(driver, baseUrl());
    }

    @After("@ui or @smoke")
    public void tearDown() {
        if (driver != null) {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            try {
                Path dest = Paths.get("target/screenshot.png");
                Files.createDirectories(dest.getParent());
                Files.copy(src.toPath(), dest);
            } catch (Exception e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }

    @Soit("je suis sur la page d'accueil")
    public void je_suis_sur_la_page_d_accueil() {
        homePage.ouvrir();
    }

    @Quand("j'ajoute l'étudiant {string} avec l'email {string}")
    public void j_ajoute_l_etudiant_avec_l_email(String nom, String email) {
        homePage.ajouter(nom, email);
    }

    @Alors("le message {string} est affiché")
    public void le_message_est_affiche(String msg) {
        assert homePage.message().contains(msg);
    }

    @Alors("je vois un étudiant avec le nom {string} et l'email {string}")
    public void je_vois_un_etudiant_avec_le_nom_et_l_email(String nom, String email) {
        assert homePage.noms().stream().anyMatch(n -> n.contains(nom) && n.contains(email));
    }

    @Alors("je vois un étudiant avec le nom {string} dans la liste")
    public void je_vois_un_etudiant_avec_le_nom_dans_la_liste(String nom) {
        assert homePage.noms().stream().anyMatch(n -> n.contains(nom));
    }

    @Alors("je ne vois pas d'étudiant avec l'email {string} dans la liste")
    public void je_ne_vois_pas_d_etudiant_avec_l_email_dans_la_liste(String email) {
        assert homePage.noms().stream().noneMatch(n -> n.contains(email));
    }

    @Quand("j'ajoute depuis l'interface un étudiant avec un email unique")
    public void j_ajoute_depuis_l_interface_un_etudiant_avec_un_email_unique() {
        nomAjoute = "SmokeTest" + System.currentTimeMillis();
        homePage.ajouter(nomAjoute, nomAjoute + "@test.com");
    }

    @Alors("l'étudiant ajouté apparaît dans la liste affichée")
    public void l_etudiant_ajoute_apparait_dans_la_liste_affichee() {
        assert homePage.noms().stream().anyMatch(n -> n.contains(nomAjoute));
    }
}
