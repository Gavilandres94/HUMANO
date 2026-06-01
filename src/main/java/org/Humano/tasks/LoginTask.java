package org.Humano.tasks;

import org.Humano.UI.LoginUI;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginTask {

    private WebDriver driver;

    public LoginTask(WebDriver driver) {
        this.driver = driver;
    }

    public void ejecutar(String entidad, String usuario, String contraseña) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement campoentidad = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(LoginUI.CAMPO_ENTIDAD)));
        campoentidad.clear();
        campoentidad.sendKeys(entidad);
        campoentidad.sendKeys(Keys.TAB);
        Thread.sleep(500);

        WebElement campousuario = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(LoginUI.CAMPO_USUARIO)));
        campousuario.click();
        campousuario.sendKeys(usuario);
        Thread.sleep(500);

        WebElement campoclave = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(LoginUI.CAMPO_CLAVE)));
        campoclave.click();
        campoclave.sendKeys(contraseña);
        Thread.sleep(500);



        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(LoginUI.BOTON_INGRESAR))).click();
        Thread.sleep(1000);

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='PanelIzquierdoUC1_PP']"))
        );
    }
}