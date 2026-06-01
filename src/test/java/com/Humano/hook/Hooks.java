package com.Humano.hook;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import com.Humano.stepdefinitions.HumanoStepDefinitions;

public class Hooks {

    WebDriver driver;

    @Before
    public void setUp() {
        System.out.println("Iniciando prueba...");
    }

    @After
    public void tearDown() {
        WebDriver activeDriver = HumanoStepDefinitions.getDriver();
        if (activeDriver != null) {
            activeDriver.quit();
        }
        System.out.println("Finalizando prueba...");
    }
}
