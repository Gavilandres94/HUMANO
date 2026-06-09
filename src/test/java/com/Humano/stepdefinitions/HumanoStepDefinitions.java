package com.Humano.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.Humano.tasks.LoginTask;
import org.openqa.selenium.By;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class HumanoStepDefinitions {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {}
            driver = null;
        }
    }

    @Given("el usuario abre el sistema Humano")
    public void elUsuarioAbreElSistemaHumano() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-popup-blocking");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://betahumano.soportelogico.co/Humano_Sql/Ingresar.aspx");
        Thread.sleep(3000);
    }

    @When("ingresa sus credenciales {string} {string} {string}")
    public void ingresaSusCredenciales(String entidad, String usuario, String contrasena) throws InterruptedException {
        new LoginTask(driver).ejecutar(entidad, usuario, contrasena);
    }

}