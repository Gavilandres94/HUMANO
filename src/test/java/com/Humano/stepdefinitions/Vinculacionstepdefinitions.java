package com.Humano.stepdefinitions;


import io.cucumber.java.en.When;
import org.Humano.tasks.VinculacionTask;
import org.openqa.selenium.WebDriver;

public class Vinculacionstepdefinitions {
    private VinculacionTask vinculacionTask;
    
    public void setDriver(WebDriver driver) {
        this.vinculacionTask = new VinculacionTask(driver);
    }


    @When("el usuario ingresa a vinculacion")
    public void elusuarioingresaavinculacion() throws InterruptedException {

        WebDriver driver = com.Humano.stepdefinitions.HumanoStepDefinitions.getDriver();
        VinculacionTask vinculacionTask = new VinculacionTask(driver);
        vinculacionTask.ingresarAVinculacion();

    }

    @When("el usuario filtra por estado {string} y metodo de vacaciones {string}")
    public void elusuariofiltraporestado(String estado, String metodovacaciones) throws InterruptedException {

        WebDriver driver = com.Humano.stepdefinitions.HumanoStepDefinitions.getDriver();
        VinculacionTask vinculacionTask = new VinculacionTask(driver);
        vinculacionTask.filtrarPorEstadoYMetodo(estado, metodovacaciones);

    }
}