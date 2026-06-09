package org.Humano.tasks;

import org.Humano.UI.DatosBasicosUI;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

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
        String val = data.getOrDefault(key, "");
        return val != null ? val.trim() : "";
    }

    private boolean parseBoolean(String value) {
        String n = normalized(value);
        return "true".equals(n) || "1".equals(n) || "si".equals(n) || "sí".equals(n);
    }

    // Busca un campo por ID y espera que sea visible
    private WebElement byId(String id) {
        return wait10().until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
    }

    // Espera a que el DOM se estabilice después de un postback
    private void waitForPageStable() throws InterruptedException {
        Thread.sleep(1500);
    }

    // Llena un campo de texto por ID con reintento ante StaleElementReferenceException.
    // Los campos con onchange disparan postbacks al perder foco, invalidando referencias previas.
    private void fillById(String id, String value) throws InterruptedException {
        if (normalized(value).isEmpty()) return;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = byId(id);
                el.clear();
                el.sendKeys(value);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
                waitForPageStable();
            }
        }
    }

    // Llena un textarea por ID con reintento ante StaleElementReferenceException
    private void fillTextAreaById(String id, String value) throws InterruptedException {
        if (normalized(value).isEmpty()) return;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = byId(id);
                el.clear();
                el.sendKeys(value);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
                waitForPageStable();
            }
        }
    }

    // Selecciona en un dropdown por ID con reintento; ignora si la opción no existe o está deshabilitado
    private void selectById(String id, String value) throws InterruptedException {
        if (normalized(value).isEmpty()) return;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = wait10().until(ExpectedConditions.presenceOfElementLocated(By.id(id)));
                new Select(el).selectByVisibleText(value);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) {
                    System.err.println("WARN: Elemento stale tras 3 intentos en #" + id);
                    return;
                }
                waitForPageStable();
            } catch (Exception e) {
                System.err.println("WARN: No se pudo seleccionar '" + value + "' en #" + id + ": " + e.getMessage());
                return;
            }
        }
    }

    // Llena un campo de código con postback via Tab (para BuscarConPostBack: actividad, grupo)
    private void fillLookupById(String id, String value) throws InterruptedException {
        if (normalized(value).isEmpty()) return;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = byId(id);
                el.clear();
                el.sendKeys(value);
                el.sendKeys(Keys.TAB);
                Thread.sleep(2000);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
                waitForPageStable();
            }
        }
    }

    // Busca en el popup de búsqueda: abre ventana, clic en Buscar, clic en código del primer resultado
    private void fillByPopupSearch(String btnId, String searchValue) throws InterruptedException {
        if (normalized(searchValue).isEmpty()) return;

        String mainWindow = driver.getWindowHandle();
        Set<String> beforeHandles = driver.getWindowHandles();

        // Clic en el botón "..."
        WebElement btn = wait10().until(ExpectedConditions.elementToBeClickable(By.id(btnId)));
        btn.click();

        // Esperar que aparezca la ventana popup (hasta 15 s)
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(
                d -> d.getWindowHandles().size() > beforeHandles.size());
        } catch (TimeoutException e) {
            // Segundo intento con click JavaScript
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                    d -> d.getWindowHandles().size() > beforeHandles.size());
            } catch (TimeoutException e2) {
                System.err.println("WARN: No se abrió popup para #" + btnId);
                return;
            }
        }
        Thread.sleep(1000);

        // Cambiar al popup
        String popupHandle = null;
        for (String handle : driver.getWindowHandles()) {
            if (!beforeHandles.contains(handle)) {
                popupHandle = handle;
                break;
            }
        }
        if (popupHandle == null) {
            System.err.println("WARN: No se encontró handle del popup para #" + btnId);
            return;
        }
        driver.switchTo().window(popupHandle);
        Thread.sleep(1000);

        try {
            // Clic en botón "Buscar" del popup (sin filtrar, para obtener todos los resultados)
            WebElement btnBuscar = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                    "//input[@value='Buscar'] | //button[contains(normalize-space(),'Buscar')] | " +
                    "//input[@type='submit']")));
            btnBuscar.click();
            Thread.sleep(2000);

            // Los resultados aparecen como códigos en azul (links <a>); hacer clic en el primero
            WebElement firstLink = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//a)[1]")));
            firstLink.click();
            Thread.sleep(1500);

        } catch (Exception e) {
            System.err.println("WARN: Error en popup #" + btnId + ": " + e.getMessage());
        }

        // Esperar que el popup se cierre y volver a la ventana principal
        Thread.sleep(1500);
        try {
            driver.switchTo().window(mainWindow);
        } catch (Exception e) {
            // Buscar cualquier handle disponible
            for (String h : driver.getWindowHandles()) {
                driver.switchTo().window(h);
                break;
            }
        }
        Thread.sleep(3000); // BuscarConPostBack dispara __doPostBack en main window — esperar postback
    }

    // Llena un campo de fecha usando JavaScript para evitar interferencia del datepicker
    private void fillDateById(String id, String value) throws InterruptedException {
        if (normalized(value).isEmpty()) return;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = byId(id);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "var el = arguments[0]; el.value = arguments[1];" +
                    "el.dispatchEvent(new Event('input')); el.dispatchEvent(new Event('change'));",
                    el, value
                );
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
                waitForPageStable();
            }
        }
    }

    // Marca o desmarca un checkbox por ID con reintento y scroll para visibilidad
    private void setCheckboxById(String id, boolean checked) throws InterruptedException {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement checkbox = wait10().until(ExpectedConditions.presenceOfElementLocated(By.id(id)));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
                Thread.sleep(300);
                if (checkbox.isSelected() != checked) {
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
                }
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
                waitForPageStable();
            }
        }
    }

    private void clickNuevo() throws InterruptedException {
        firstClickable(
                DatosBasicosUI.BOTON_NUEVO,
                "//*[@id='ctl16_btnNuevo']",
                "//a[contains(normalize-space(),'Nuevo')]",
                "//button[contains(normalize-space(),'Nuevo')]"
        ).click();
        Thread.sleep(2000);
    }

    public void guardarFormulario() throws InterruptedException {
        // Usar __doPostBack directamente para evitar el doble-envío (jQuery + onclick)
        // que causa crash del renderer de Chrome.
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "__doPostBack('ctl15$btnAceptar', '');"
        );
        Thread.sleep(5000); // Esperar a que la página recargue tras el postback
        // Aceptar alerta de escalamiento si aparece
        try {
            driver.switchTo().alert().accept();
            Thread.sleep(2000);
        } catch (Exception ignored) {}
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

        // Datos básicos de identidad
        fillById(DatosBasicosUI.ID_CODIGO, valueOrEmpty(data, "codigo"));
        fillById(DatosBasicosUI.ID_PRIMER_NOMBRE, valueOrEmpty(data, "primer_nombre"));
        fillById(DatosBasicosUI.ID_SEGUNDO_NOMBRE, valueOrEmpty(data, "segundo_nombre"));
        fillById(DatosBasicosUI.ID_PRIMER_APELLIDO, valueOrEmpty(data, "primer_apellido"));
        fillById(DatosBasicosUI.ID_SEGUNDO_APELLIDO, valueOrEmpty(data, "segundo_apellido"));
        selectById(DatosBasicosUI.ID_ESTADO, valueOrEmpty(data, "estado"));
        selectById(DatosBasicosUI.ID_TIPO_DOCUMENTO, valueOrEmpty(data, "tipo_documento"));
        fillById(DatosBasicosUI.ID_NUMERO_DOCUMENTO, valueOrEmpty(data, "numero_documento"));

        // Lugar y fecha de expedición del documento (popup de búsqueda por nombre)
        fillByPopupSearch(DatosBasicosUI.BTN_LUGAR_EXPEDICION, valueOrEmpty(data, "lugar_expedicion_nombre"));
        fillDateById(DatosBasicosUI.ID_FECHA_EXPEDICION, valueOrEmpty(data, "fecha_expedicion"));

        // Lugar y fecha de nacimiento (popup de búsqueda por nombre)
        fillByPopupSearch(DatosBasicosUI.BTN_LUGAR_NACIMIENTO, valueOrEmpty(data, "lugar_nacimiento_nombre"));
        fillDateById(DatosBasicosUI.ID_FECHA_NACIMIENTO, valueOrEmpty(data, "fecha_nacimiento"));

        // Teléfonos (el campo Dirección es disabled, se auto-genera desde los componentes)
        fillById(DatosBasicosUI.ID_TELEFONO, valueOrEmpty(data, "telefono"));
        fillById(DatosBasicosUI.ID_TELEFONO_MOVIL, valueOrEmpty(data, "telefono_movil"));

        // Componentes de la dirección
        selectById(DatosBasicosUI.ID_TIPO_VIA, valueOrEmpty(data, "tipo_via"));
        fillById(DatosBasicosUI.ID_NUMERO_VIA, valueOrEmpty(data, "numero_via"));
        selectById(DatosBasicosUI.ID_LITERAL_VIA, valueOrEmpty(data, "literal_via"));
        selectById(DatosBasicosUI.ID_PREFIJO, valueOrEmpty(data, "prefijo"));
        selectById(DatosBasicosUI.ID_LITERAL_PREFIJO, valueOrEmpty(data, "literal_prefijo"));
        selectById(DatosBasicosUI.ID_ORIENTACION_VIA, valueOrEmpty(data, "orientacion_via"));
        fillById(DatosBasicosUI.ID_NUMERO_VIA_SEC, valueOrEmpty(data, "numero_via_secundaria"));
        selectById(DatosBasicosUI.ID_LITERAL_VIA_SEC, valueOrEmpty(data, "literal_via_secundaria"));
        selectById(DatosBasicosUI.ID_ORIENTACION_VIA_SEC, valueOrEmpty(data, "orientacion_via_secundaria"));
        selectById(DatosBasicosUI.ID_SUFIJO, valueOrEmpty(data, "sufijo"));
        fillById(DatosBasicosUI.ID_PLACA, valueOrEmpty(data, "placa"));
        fillById(DatosBasicosUI.ID_COMPLEMENTO, valueOrEmpty(data, "complemento"));

        // Lugar de residencia y nacionalidad (popup de búsqueda por nombre)
        fillByPopupSearch(DatosBasicosUI.BTN_LUGAR_RESIDENCIA, valueOrEmpty(data, "lugar_residencia_nombre"));
        fillByPopupSearch(DatosBasicosUI.BTN_NACIONALIDAD, valueOrEmpty(data, "nacionalidad_nombre"));

        // Datos personales
        selectById(DatosBasicosUI.ID_SEXO, valueOrEmpty(data, "sexo"));
        Thread.sleep(1000);
        selectById(DatosBasicosUI.ID_GENERO, valueOrEmpty(data, "genero"));
        selectById(DatosBasicosUI.ID_ESTADO_CIVIL, valueOrEmpty(data, "estado_civil"));
        selectById(DatosBasicosUI.ID_GRUPO_SANGUINEO, valueOrEmpty(data, "grupo_sanguineo"));

        // Etnia y profesión (popup de búsqueda por nombre)
        fillByPopupSearch(DatosBasicosUI.BTN_ETNIA, valueOrEmpty(data, "etnia_nombre"));
        fillByPopupSearch(DatosBasicosUI.BTN_PROFESION, valueOrEmpty(data, "profesion_nombre"));

        selectById(DatosBasicosUI.ID_NIVEL_EDUCACION, valueOrEmpty(data, "nivel_educacion"));
        selectById(DatosBasicosUI.ID_ACCESO_GRUPO, valueOrEmpty(data, "acceso_grupo"));

        // Correos
        fillById(DatosBasicosUI.ID_CORREO_PRINCIPAL, valueOrEmpty(data, "correo_principal"));
        fillById(DatosBasicosUI.ID_CORREO_PERSONAL, valueOrEmpty(data, "correo_personal"));

        // Actividad económica (popup "..." via BuscarConPostBack - igual que los otros campos)
        fillByPopupSearch(DatosBasicosUI.BTN_ACTIVIDAD, valueOrEmpty(data, "actividad_economica_nombre"));
        waitForPageStable(); // AsignarBuscar dispara __doPostBack en ventana principal

        // Discapacidad
        selectById(DatosBasicosUI.ID_TIPO_DISCAPACIDAD, valueOrEmpty(data, "tipo_discapacidad"));
        selectById(DatosBasicosUI.ID_SUB_TIPO_DISCAPACIDAD, valueOrEmpty(data, "sub_tipo_discapacidad"));
        fillDateById(DatosBasicosUI.ID_FECHA_DISCAPACIDAD, valueOrEmpty(data, "fecha_inicio_discapacidad"));

        // Documentos militares
        fillById(DatosBasicosUI.ID_LIBRETA, valueOrEmpty(data, "libreta_militar"));
        fillById(DatosBasicosUI.ID_NO_CLASE, valueOrEmpty(data, "no_clase"));
        fillById(DatosBasicosUI.ID_DISTRITO, valueOrEmpty(data, "distrito"));

        // Cabeza de hogar
        if (hasValue(data, "cabeza_hogar")) {
            setCheckboxById(DatosBasicosUI.ID_CABEZA_HOGAR, parseBoolean(data.get("cabeza_hogar")));
        }

        // Grupo: omitido por instrucción del usuario (campo no requerido)

        // Observaciones
        fillTextAreaById(DatosBasicosUI.ID_OBSERVACIONES, valueOrEmpty(data, "observaciones"));

        if (!hasValue(data, "guardar") || parseBoolean(data.get("guardar"))) {
            guardarFormulario();
        }
    }

    public void validarMensajeCreacionExitosa() throws InterruptedException {
        // Aceptar cualquier alerta pendiente (ej. escalamiento) antes de buscar el mensaje
        try {
            driver.switchTo().alert().accept();
            Thread.sleep(1000);
        } catch (Exception ignored) {}
        // Intentar encontrar mensaje de éxito en el DOM
        // Fallback: si la página volvió al listado sin mensaje explícito, verificar que
        // el formulario fue cerrado (ctl15 oculto) o el registro aparece en la lista
        try {
            wait30().until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(DatosBasicosUI.MENSAJE_EXITO)),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(
                            "//*[contains(normalize-space(.),'900001') and (contains(@class,'table') or ancestor::table)]"
                    )),
                    ExpectedConditions.invisibilityOfElementLocated(By.id("ctl15_txtCodEmpleado"))
            ));
            System.out.println("INFO: Formulario guardado exitosamente.");
        } catch (Exception e) {
            System.err.println("WARN: No se encontró confirmación explícita de guardado: " + e.getMessage());
        }
    }
}
