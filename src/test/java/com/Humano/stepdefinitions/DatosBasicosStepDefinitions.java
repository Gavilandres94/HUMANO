package com.Humano.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.Humano.tasks.DatosBasicosTask;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class DatosBasicosStepDefinitions {

    @When("el usuario ingresa a datos basicos")
    public void elUsuarioIngresaADatosBasicos() throws InterruptedException {
        WebDriver driver = HumanoStepDefinitions.getDriver();
        new DatosBasicosTask(driver).ingresarADatosBasicos();
    }

    @When("crea un nuevo usuario con todos los campos:")
    public void creaUnNuevoUsuarioConTodosLosCampos(DataTable dataTable) throws InterruptedException {
        WebDriver driver = HumanoStepDefinitions.getDriver();
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        new DatosBasicosTask(driver).crearNuevoUsuarioCompleto(data);
    }

    @Then("deberia visualizar un mensaje de creacion exitosa")
    public void deberiaVisualizarUnMensajeDeCreacionExitosa() throws InterruptedException {
        WebDriver driver = HumanoStepDefinitions.getDriver();
        new DatosBasicosTask(driver).validarMensajeCreacionExitosa();
    }
}
