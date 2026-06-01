package org.Humano.tasks;

import net.serenitybdd.annotations.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class VinculacionTask {

    private WebDriver driver;

    public VinculacionTask(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Ingresar al modulo de Vinculacion")
    public void ingresarAVinculacion() throws InterruptedException {

        WebElement menuPlanta = getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/form/div[3]/div[1]/div[3]/div[1]/div/div/div/div[1]/nav/ul/li[2]/a")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", menuPlanta);
        Thread.sleep(500);

       WebElement menuInfoVinculacion = getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='PanelIzquierdoUC1_PPVI']")));
       menuInfoVinculacion.click();
       Thread.sleep(500);

        WebElement menuVinculacion = getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='PanelIzquierdoUC1_PPVIN']")));
        menuVinculacion.click();
        Thread.sleep(500);
    }

    @Step("Filtrar por estado '{0}' y metodo '{1}'")
    public void filtrarPorEstadoYMetodo(String estado, String metodovacaciones) throws InterruptedException {

        getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='pnlHerramientasFormulario_btnHG_Filtro']"))).click();
        Thread.sleep(1000);


        WebElement dropEstado = getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='ctl16_ddlCodVinculacionEstado']")));
        new Select(dropEstado).selectByVisibleText(estado);
        Thread.sleep(1000);

        WebElement dropMetodo = getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='ctl16_ddlCodMetodoVacaciones']")));
        new Select(dropMetodo).selectByVisibleText(metodovacaciones);
        Thread.sleep(1000);

        getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='ctl16_btnBuscar']"))).click();
        Thread.sleep(2000);
    }
}