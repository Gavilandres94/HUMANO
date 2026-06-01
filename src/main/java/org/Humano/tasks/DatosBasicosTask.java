package org.Humano.tasks;

import org.Humano.UI.DatosBasicosUI;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Locale;
import java.util.Map;

public class DatosBasicosTask {

    private final WebDriver driver;

    public DatosBasicosTask(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait wait10() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private WebDriverWait wait30() {
        return new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private WebElement firstClickable(String... xpaths) {
        TimeoutException lastError = null;
        for (String xpath : xpaths) {
            try {
                return wait10().until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            } catch (TimeoutException e) {
                lastError = e;
            }
        }
        throw new TimeoutException("No se encontro un elemento clickable con los XPaths configurados.", lastError);
    }

    private String normalized(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    private boolean hasValue(Map<String, String> data, String key) {
        return data.containsKey(key) && !normalized(data.get(key)).isEmpty();
    }

    private String valueOrEmpty(Map<String, String> data, String key) {
        return data.getOrDefault(key, "").trim();
    }

    private boolean parseBoolean(String value) {
        String normalized = normalized(value);
        return "true".equals(normalized) || "1".equals(normalized) || "si".equals(normalized) || "sí".equals(normalized);
    }

    private WebElement targetByLabel(String label, int occurrence, String tag) {
        String xpath;
        if ("input".equals(tag)) {
            xpath = DatosBasicosUI.inputByLabel(label, occurrence);
        } else if ("select".equals(tag)) {
            xpath = DatosBasicosUI.selectByLabel(label, occurrence);
        } else if ("textarea".equals(tag)) {
            xpath = DatosBasicosUI.textareaByLabel(label, occurrence);
        } else {
            throw new IllegalArgumentException("Tipo de campo no soportado: " + tag);
        }
        return wait10().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    private void fillInputByLabel(String label, int occurrence, String value) {
        if (normalized(value).isEmpty()) {
            return;
        }
        WebElement field = targetByLabel(label, occurrence, "input");
        field.clear();
        field.sendKeys(value);
    }

    private void fillTextAreaByLabel(String label, int occurrence, String value) {
        if (normalized(value).isEmpty()) {
            return;
        }
        WebElement field = targetByLabel(label, occurrence, "textarea");
        field.clear();
        field.sendKeys(value);
    }

    private void selectByLabel(String label, int occurrence, String value) {
        if (normalized(value).isEmpty()) {
            return;
        }
        WebElement selectField = targetByLabel(label, occurrence, "select");
        new Select(selectField).selectByVisibleText(value);
    }

    private void setCheckboxByLabel(String label, boolean checked) {
        String xpath = DatosBasicosUI.checkboxByLabel(label);
        WebElement checkbox = wait10().until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        if (checkbox.isSelected() != checked) {
            checkbox.click();
        }
    }

    private void clickNuevo() throws InterruptedException {
        firstClickable(
                DatosBasicosUI.BOTON_NUEVO,
                "//*[@id='ctl16_btnNuevo']",
                "//a[contains(normalize-space(),'Nuevo')]",
                "//button[contains(normalize-space(),'Nuevo')]"
        ).click();
        Thread.sleep(1000);
    }

    public void guardarFormulario() throws InterruptedException {
        firstClickable(
                DatosBasicosUI.BOTON_GUARDAR,
                "//*[@id='ctl16_btnGuardar']",
                "//a[contains(normalize-space(),'Guardar')]",
                "//button[contains(normalize-space(),'Guardar')]"
        ).click();
        Thread.sleep(1000);
    }

    public void ingresarADatosBasicos() throws InterruptedException {
        WebElement menuPlanta = firstClickable(
                DatosBasicosUI.MENU_PLANTA_PERSONAL,
                "/html/body/form/div[3]/div[1]/div[3]/div[1]/div/div/div/div[1]/nav/ul/li[2]/a"
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", menuPlanta);
        Thread.sleep(500);

        WebElement menuDatosBasicos = firstClickable(
                DatosBasicosUI.MENU_DATOS_BASICOS_ID,
                DatosBasicosUI.MENU_DATOS_BASICOS_TEXTO,
                "//*[@id='PanelIzquierdoUC1_PPDBA']"
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", menuDatosBasicos);
        Thread.sleep(500);
    }

    public void crearNuevoUsuarioCompleto(Map<String, String> data) throws InterruptedException {
        clickNuevo();

        fillInputByLabel(DatosBasicosUI.LBL_CODIGO, 1, valueOrEmpty(data, "codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_PRIMER_NOMBRE, 1, valueOrEmpty(data, "primer_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_SEGUNDO_NOMBRE, 1, valueOrEmpty(data, "segundo_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_PRIMER_APELLIDO, 1, valueOrEmpty(data, "primer_apellido"));
        fillInputByLabel(DatosBasicosUI.LBL_SEGUNDO_APELLIDO, 1, valueOrEmpty(data, "segundo_apellido"));
        selectByLabel(DatosBasicosUI.LBL_ESTADO, 1, valueOrEmpty(data, "estado"));
        selectByLabel(DatosBasicosUI.LBL_TIPO_DOCUMENTO, 1, valueOrEmpty(data, "tipo_documento"));
        fillInputByLabel(DatosBasicosUI.LBL_NUMERO_DOCUMENTO, 1, valueOrEmpty(data, "numero_documento"));
        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_EXPEDICION, 1, valueOrEmpty(data, "lugar_expedicion_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_EXPEDICION, 2, valueOrEmpty(data, "lugar_expedicion_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_FECHA_EXPEDICION, 1, valueOrEmpty(data, "fecha_expedicion"));
        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_NACIMIENTO, 1, valueOrEmpty(data, "lugar_nacimiento_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_NACIMIENTO, 2, valueOrEmpty(data, "lugar_nacimiento_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_FECHA_NACIMIENTO, 1, valueOrEmpty(data, "fecha_nacimiento"));

        fillInputByLabel(DatosBasicosUI.LBL_DIRECCION, 1, valueOrEmpty(data, "direccion"));
        fillInputByLabel(DatosBasicosUI.LBL_TELEFONO, 1, valueOrEmpty(data, "telefono"));
        fillInputByLabel(DatosBasicosUI.LBL_TELEFONO_MOVIL, 1, valueOrEmpty(data, "telefono_movil"));
        selectByLabel(DatosBasicosUI.LBL_TIPO_VIA, 1, valueOrEmpty(data, "tipo_via"));
        fillInputByLabel(DatosBasicosUI.LBL_NUMERO, 1, valueOrEmpty(data, "numero_via"));
        selectByLabel(DatosBasicosUI.LBL_LITERAL, 1, valueOrEmpty(data, "literal_via"));
        selectByLabel(DatosBasicosUI.LBL_PREFIJO, 1, valueOrEmpty(data, "prefijo"));
        selectByLabel(DatosBasicosUI.LBL_LITERAL, 2, valueOrEmpty(data, "literal_prefijo"));
        selectByLabel(DatosBasicosUI.LBL_ORIENTACION, 1, valueOrEmpty(data, "orientacion_via"));
        fillInputByLabel(DatosBasicosUI.LBL_NUMERO, 2, valueOrEmpty(data, "numero_via_secundaria"));
        selectByLabel(DatosBasicosUI.LBL_LITERAL, 3, valueOrEmpty(data, "literal_via_secundaria"));
        selectByLabel(DatosBasicosUI.LBL_ORIENTACION, 2, valueOrEmpty(data, "orientacion_via_secundaria"));
        selectByLabel(DatosBasicosUI.LBL_SUFIJO, 1, valueOrEmpty(data, "sufijo"));
        fillInputByLabel(DatosBasicosUI.LBL_PLACA, 1, valueOrEmpty(data, "placa"));
        fillInputByLabel(DatosBasicosUI.LBL_COMPLEMENTO, 1, valueOrEmpty(data, "complemento"));

        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_RESIDENCIA, 1, valueOrEmpty(data, "lugar_residencia_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_LUGAR_RESIDENCIA, 2, valueOrEmpty(data, "lugar_residencia_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_NACIONALIDAD, 1, valueOrEmpty(data, "nacionalidad_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_NACIONALIDAD, 2, valueOrEmpty(data, "nacionalidad_nombre"));
        selectByLabel(DatosBasicosUI.LBL_SEXO, 1, valueOrEmpty(data, "sexo"));
        selectByLabel(DatosBasicosUI.LBL_GENERO, 1, valueOrEmpty(data, "genero"));
        selectByLabel(DatosBasicosUI.LBL_ESTADO_CIVIL, 1, valueOrEmpty(data, "estado_civil"));
        selectByLabel(DatosBasicosUI.LBL_GRUPO_SANGUINEO, 1, valueOrEmpty(data, "grupo_sanguineo"));
        fillInputByLabel(DatosBasicosUI.LBL_ETNIA, 1, valueOrEmpty(data, "etnia_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_ETNIA, 2, valueOrEmpty(data, "etnia_nombre"));
        fillInputByLabel(DatosBasicosUI.LBL_PROFESION, 1, valueOrEmpty(data, "profesion_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_PROFESION, 2, valueOrEmpty(data, "profesion_nombre"));
        selectByLabel(DatosBasicosUI.LBL_NIVEL_EDUCACION, 1, valueOrEmpty(data, "nivel_educacion"));
        selectByLabel(DatosBasicosUI.LBL_ACCESO_GRUPO, 1, valueOrEmpty(data, "acceso_grupo"));
        fillInputByLabel(DatosBasicosUI.LBL_CORREO_PRINCIPAL, 1, valueOrEmpty(data, "correo_principal"));
        fillInputByLabel(DatosBasicosUI.LBL_CORREO_PERSONAL, 1, valueOrEmpty(data, "correo_personal"));
        fillInputByLabel(DatosBasicosUI.LBL_ACTIVIDAD_ECONOMICA, 1, valueOrEmpty(data, "actividad_economica_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_ACTIVIDAD_ECONOMICA, 2, valueOrEmpty(data, "actividad_economica_nombre"));
        selectByLabel(DatosBasicosUI.LBL_TIPO_DISCAPACIDAD, 1, valueOrEmpty(data, "tipo_discapacidad"));
        selectByLabel(DatosBasicosUI.LBL_SUB_TIPO_DISCAPACIDAD, 1, valueOrEmpty(data, "sub_tipo_discapacidad"));
        fillInputByLabel(DatosBasicosUI.LBL_FECHA_INICIO_DISCAPACIDAD, 1, valueOrEmpty(data, "fecha_inicio_discapacidad"));
        fillInputByLabel(DatosBasicosUI.LBL_LIBRETA_MILITAR, 1, valueOrEmpty(data, "libreta_militar"));
        fillInputByLabel(DatosBasicosUI.LBL_NO_CLASE, 1, valueOrEmpty(data, "no_clase"));
        fillInputByLabel(DatosBasicosUI.LBL_DISTRITO, 1, valueOrEmpty(data, "distrito"));
        fillInputByLabel(DatosBasicosUI.LBL_GRUPO, 1, valueOrEmpty(data, "grupo_codigo"));
        fillInputByLabel(DatosBasicosUI.LBL_GRUPO, 2, valueOrEmpty(data, "grupo_nombre"));
        fillTextAreaByLabel(DatosBasicosUI.LBL_OBSERVACIONES, 1, valueOrEmpty(data, "observaciones"));

        if (hasValue(data, "cabeza_hogar")) {
            setCheckboxByLabel(DatosBasicosUI.LBL_CABEZA_HOGAR, parseBoolean(data.get("cabeza_hogar")));
        }

        if (!hasValue(data, "guardar") || parseBoolean(data.get("guardar"))) {
            guardarFormulario();
        }
    }

    public void validarMensajeCreacionExitosa() {
        wait30().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(DatosBasicosUI.MENSAJE_EXITO)));
    }
}
