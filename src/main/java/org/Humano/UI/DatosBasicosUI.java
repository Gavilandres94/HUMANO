package org.Humano.UI;

import java.util.Locale;

public class DatosBasicosUI {

    private DatosBasicosUI() {
    }

    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZÁÉÍÓÚ";
    public static final String LOWER = "abcdefghijklmnopqrstuvwxyzáéíóú";

    public static final String MENU_PLANTA_PERSONAL = "//*[@id='PanelIzquierdoUC1_PP']";
    public static final String MENU_DATOS_BASICOS_ID = "//*[@id='PanelIzquierdoUC1_PPDB']";
    public static final String MENU_DATOS_BASICOS_TEXTO = "//a[contains(normalize-space(),'Datos B') or contains(normalize-space(),'Datos b')]";
    public static final String BOTON_NUEVO = "//*[@id='pnlHerramientasFormulario_btnHG_Nuevo']";
    public static final String BOTON_GUARDAR = "//*[@id='pnlHerramientasFormulario_btnHG_Guardar']";
    public static final String MENSAJE_EXITO = "//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'guardad') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'éxito') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'exito')]";

    public static final String LBL_CODIGO = "Código";
    public static final String LBL_PRIMER_NOMBRE = "Primer Nombre";
    public static final String LBL_SEGUNDO_NOMBRE = "Segundo Nombre";
    public static final String LBL_PRIMER_APELLIDO = "Primer Apellido";
    public static final String LBL_SEGUNDO_APELLIDO = "Segundo Apellido";
    public static final String LBL_ESTADO = "Estado";
    public static final String LBL_TIPO_DOCUMENTO = "Tipo Documento";
    public static final String LBL_NUMERO_DOCUMENTO = "Número Documento";
    public static final String LBL_LUGAR_EXPEDICION = "Lugar de Expedición";
    public static final String LBL_FECHA_EXPEDICION = "Fecha Expedición";
    public static final String LBL_LUGAR_NACIMIENTO = "Lugar de Nacimiento";
    public static final String LBL_FECHA_NACIMIENTO = "Fecha Nacimiento";
    public static final String LBL_DIRECCION = "Dirección";
    public static final String LBL_TELEFONO = "Teléfono";
    public static final String LBL_TELEFONO_MOVIL = "Teléfono Móvil";
    public static final String LBL_TIPO_VIA = "Tipo Vía";
    public static final String LBL_NUMERO = "Número";
    public static final String LBL_LITERAL = "Literal";
    public static final String LBL_PREFIJO = "Prefijo";
    public static final String LBL_ORIENTACION = "Orientación";
    public static final String LBL_SUFIJO = "Sufijo";
    public static final String LBL_PLACA = "Placa";
    public static final String LBL_COMPLEMENTO = "Complemento";
    public static final String LBL_LUGAR_RESIDENCIA = "Lugar Residencia";
    public static final String LBL_NACIONALIDAD = "Nacionalidad";
    public static final String LBL_SEXO = "Sexo";
    public static final String LBL_GENERO = "Género";
    public static final String LBL_ESTADO_CIVIL = "Estado Civil";
    public static final String LBL_GRUPO_SANGUINEO = "Grupo Sanguíneo";
    public static final String LBL_ETNIA = "Etnia";
    public static final String LBL_PROFESION = "Profesión";
    public static final String LBL_NIVEL_EDUCACION = "Nivel Educación";
    public static final String LBL_ACCESO_GRUPO = "Acceso Grupo";
    public static final String LBL_CORREO_PRINCIPAL = "Correo Principal";
    public static final String LBL_CORREO_PERSONAL = "Correo Personal";
    public static final String LBL_ACTIVIDAD_ECONOMICA = "Actividad Económica Principal";
    public static final String LBL_TIPO_DISCAPACIDAD = "Tipo Discapacidad";
    public static final String LBL_SUB_TIPO_DISCAPACIDAD = "Sub Tipo Discapacidad";
    public static final String LBL_FECHA_INICIO_DISCAPACIDAD = "Fecha Inicio Discapacidad";
    public static final String LBL_LIBRETA_MILITAR = "Libreta Militar";
    public static final String LBL_NO_CLASE = "No. Clase";
    public static final String LBL_DISTRITO = "Distrito";
    public static final String LBL_CABEZA_HOGAR = "Cabeza de Hogar";
    public static final String LBL_GRUPO = "Grupo";
    public static final String LBL_OBSERVACIONES = "Observaciones";

    public static String inputByLabel(String label, int occurrence) {
        return "(" + labelBaseXpath(label) + "/following::input[not(@type='hidden') and not(@disabled)])[" + occurrence + "]";
    }

    public static String selectByLabel(String label, int occurrence) {
        return "(" + labelBaseXpath(label) + "/following::select[not(@disabled)])[" + occurrence + "]";
    }

    public static String textareaByLabel(String label, int occurrence) {
        return "(" + labelBaseXpath(label) + "/following::textarea[not(@disabled)])[" + occurrence + "]";
    }

    public static String checkboxByLabel(String label) {
        return "(" + labelBaseXpath(label) + "/preceding::input[@type='checkbox'][1] | "
                + labelBaseXpath(label) + "/following::input[@type='checkbox'][1])[1]";
    }

    private static String labelBaseXpath(String label) {
        return "//*[self::label or self::span or self::td or self::div]"
                + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'"
                + label.toLowerCase(Locale.ROOT) + "')]";
    }
}
