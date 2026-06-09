package org.Humano.UI;

import java.util.Locale;

public class DatosBasicosUI {

    private DatosBasicosUI() {
    }

    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZÁÉÍÓÚ";
    public static final String LOWER = "abcdefghijklmnopqrstuvwxyzáéíóú";

    // Navegación y botones de toolbar
    public static final String MENU_PLANTA_PERSONAL = "//*[@id='PanelIzquierdoUC1_PP']";
    public static final String MENU_DATOS_BASICOS_ID = "//*[@id='PanelIzquierdoUC1_PPDB']";
    public static final String MENU_DATOS_BASICOS_TEXTO = "//a[contains(normalize-space(),'Datos B') or contains(normalize-space(),'Datos b')]";
    public static final String BOTON_NUEVO = "//*[@id='pnlHerramientasFormulario_btnHG_Nuevo']";
    public static final String BOTON_GUARDAR = "//*[@id='pnlHerramientasFormulario_btnHG_Guardar']";
    public static final String MENSAJE_EXITO = "//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'guardad') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'éxito') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'exito')]";

    // IDs directos de los campos del formulario (sección ctl15)
    public static final String ID_CODIGO               = "ctl15_txtCodEmpleado";
    public static final String ID_PRIMER_NOMBRE        = "ctl15_txtNombre1";
    public static final String ID_SEGUNDO_NOMBRE       = "ctl15_txtNombre2";
    public static final String ID_PRIMER_APELLIDO      = "ctl15_txtApellido1";
    public static final String ID_SEGUNDO_APELLIDO     = "ctl15_txtApellido2";
    public static final String ID_ESTADO               = "ctl15_ddlCodEstadoEmpleado";
    public static final String ID_TIPO_DOCUMENTO       = "ctl15_ddlCodTipoDocumento";
    public static final String ID_NUMERO_DOCUMENTO     = "ctl15_txtNumDocumento";
    public static final String ID_LUGAR_EXPEDICION_COD = "ctl15_txtCodCiudadExpedicion";
    public static final String ID_FECHA_EXPEDICION     = "ctl15_txtFechaExpedicionDocumento";
    public static final String ID_LUGAR_NACIMIENTO_COD = "ctl15_txtCodCiudadNacimiento";
    public static final String ID_FECHA_NACIMIENTO     = "ctl15_txtFechaNacimiento";
    public static final String ID_TELEFONO             = "ctl15_txtTelefono";
    public static final String ID_TELEFONO_MOVIL       = "ctl15_txtMovil";
    public static final String ID_TIPO_VIA             = "ctl15_ddlTipoViaPrincipal";
    public static final String ID_NUMERO_VIA           = "ctl15_txtNumTipoViaPrincipal";
    public static final String ID_LITERAL_VIA          = "ctl15_ddlLiteralViaPrincipal";
    public static final String ID_PREFIJO              = "ctl15_ddlPrefijo";
    public static final String ID_LITERAL_PREFIJO      = "ctl15_ddlLiteralPrefijo";
    public static final String ID_ORIENTACION_VIA      = "ctl15_ddlOrientacionViaPrincipal";
    public static final String ID_NUMERO_VIA_SEC       = "ctl15_txtNumViaSecundaria";
    public static final String ID_LITERAL_VIA_SEC      = "ctl15_ddlLiteralViaSecundaria";
    public static final String ID_ORIENTACION_VIA_SEC  = "ctl15_ddlOrientacionViaSecundaria";
    public static final String ID_SUFIJO               = "ctl15_ddlSufijo";
    public static final String ID_PLACA                = "ctl15_txtNumPlaca";
    public static final String ID_COMPLEMENTO          = "ctl15_txtComplemento";
    public static final String ID_LUGAR_RESIDENCIA_COD = "ctl15_txtCodCiudadResidencia";
    public static final String ID_NACIONALIDAD_COD     = "ctl15_txtCodPaisNacionalidad";
    public static final String ID_SEXO                 = "ctl15_ddlSexo";
    public static final String ID_GENERO               = "ctl15_ddlCodGeneroEmpleado";
    public static final String ID_ESTADO_CIVIL         = "ctl15_ddlCodEstadoCivil";
    public static final String ID_GRUPO_SANGUINEO      = "ctl15_ddlGrupoSanguineo";
    public static final String ID_ETNIA_COD            = "ctl15_txtCodEtnia";
    public static final String ID_PROFESION_COD        = "ctl15_txtCodProfesion";
    public static final String ID_NIVEL_EDUCACION      = "ctl15_ddlCodNivelEducacion";
    public static final String ID_ACCESO_GRUPO         = "ctl15_ddlCodAccesoGrupo";
    public static final String ID_CORREO_PRINCIPAL     = "ctl15_txtEMail";
    public static final String ID_CORREO_PERSONAL      = "ctl15_txtEMailPersonal";
    public static final String ID_ACTIVIDAD_COD        = "ctl15_txtCodActividad";
    public static final String ID_TIPO_DISCAPACIDAD    = "ctl15_ddlTipoDiscapacidad";
    public static final String ID_SUB_TIPO_DISCAPACIDAD = "ctl15_ddlSubTipoDiscapacidad";
    public static final String ID_FECHA_DISCAPACIDAD   = "ctl15_txtFechaDiscapacidad";
    public static final String ID_LIBRETA              = "ctl15_txtLibreta";
    public static final String ID_NO_CLASE             = "ctl15_txtLibretaClase";
    public static final String ID_DISTRITO             = "ctl15_txtDistrito";
    public static final String ID_CABEZA_HOGAR         = "ctl15_chkCabezaHogar";
    public static final String ID_GRUPO_COD            = "ctl15_txtCodGrupo";
    public static final String ID_OBSERVACIONES        = "ctl15_txtObservacion";
    public static final String BOTON_ACEPTAR              = "//*[@id='ctl15_btnAceptar']";

    // Botones "..." de búsqueda popup (Buscar)
    public static final String BTN_LUGAR_EXPEDICION  = "ctl15_btnCodCiudadExpedicion";
    public static final String BTN_LUGAR_NACIMIENTO  = "ctl15_btnCodCiudadNacimiento";
    public static final String BTN_LUGAR_RESIDENCIA  = "ctl15_btnCodCiudadResidencia";
    public static final String BTN_NACIONALIDAD      = "ctl15_btnCodPaisNacionalidad";
    public static final String BTN_ETNIA             = "ctl15_btnCodEtnia";
    public static final String BTN_PROFESION         = "ctl15_btnCodProfesion";

    // Botones "..." de búsqueda con postback (BuscarConPostBack — sin popup)
    public static final String BTN_ACTIVIDAD         = "ctl15_btnCodActividad";
    public static final String BTN_GRUPO             = "ctl15_btnCodGrupo";

    // Etiquetas de label (mantenidas para compatibilidad)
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
        String caseXlat = "translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')";
        String[] parts = label.split("[ÁÉÍÓÚáéíóúÑñ]+");
        StringBuilder predicates = new StringBuilder();
        for (String part : parts) {
            String p = part.trim().toLowerCase(Locale.ROOT);
            if (!p.isEmpty()) {
                predicates.append("[contains(").append(caseXlat).append(",'").append(p).append("')]");
            }
        }
        if (predicates.length() == 0) predicates.append("[normalize-space(.)!='']");
        return "//*[self::label or self::span or self::td or self::div]" + predicates;
    }
}
