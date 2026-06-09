# language: es
Característica: Creacion de usuario en Datos Basicos

  Escenario: Crear un nuevo usuario desde Datos Basicos con formulario completo
    Dado el usuario abre el sistema Humano
    Cuando ingresa sus credenciales "BetaSQL" "Diego.Gavilan" "humano"
    Y el usuario ingresa a datos basicos
    Y crea un nuevo usuario con todos los campos:
      | codigo                       | 1234567898                            |
      | primer_nombre                | QA                                     |
      | segundo_nombre               | Automatizado                           |
      | primer_apellido              | Pruebas                                |
      | segundo_apellido             | Humano                                 |
      | estado                       | Activo                                 |
      | tipo_documento               | C.C.                                   |
      | numero_documento             | 1234567898                             |
      | lugar_expedicion_codigo      | 11001                                  |
      | lugar_expedicion_nombre      | BOGOTA                                 |
      | fecha_expedicion             | 01/01/2020                             |
      | lugar_nacimiento_codigo      | 08001                                  |
      | lugar_nacimiento_nombre      | BARRANQUILLA                           |
      | fecha_nacimiento             | 02/02/1995                             |
      | direccion                    | CL 10 # 20 - 30                        |
      | telefono                     | 6011234567                             |
      | telefono_movil               | 3001234567                             |
      | tipo_via                     | Calle                                  |
      | numero_via                   | 10                                     |
      | literal_via                  | A                                      |
      | prefijo                      |                                        |
      | literal_prefijo              | B                                      |
      | orientacion_via              | Sur                                    |
      | numero_via_secundaria        | 20                                     |
      | literal_via_secundaria       | C                                      |
      | orientacion_via_secundaria   | Este                                   |
      | sufijo                       | BIS                                    |
      | placa                        | 30                                     |
      | complemento                  | Apto 101                               |
      | lugar_residencia_codigo      | 11001                                  |
      | lugar_residencia_nombre      | BOGOTA                                 |
      | nacionalidad_codigo          | COL                                    |
      | nacionalidad_nombre          | COLOMBIANA                             |
      | sexo                         | Femenino                               |
      | genero                       | N/A                                    |
      | estado_civil                 | Soltero/a                              |
      | grupo_sanguineo              | O+                                     |
      | etnia_codigo                 | 01                                     |
      | etnia_nombre                 | Ninguna                                |
      | profesion_codigo             | 2511                                   |
      | profesion_nombre             | Ingeniera de Sistemas                  |
      | nivel_educacion              | Profesional                             |
      | acceso_grupo                 | General                                |
      | correo_principal             | diego.gavilan@soportelogico.com.co     |
      | correo_personal              | diego.gavilan@soportelogico.com.co     |
      | actividad_economica_codigo   | 6201                                   |
      | actividad_economica_nombre   | Desarrollo de sistemas informaticos    |
      | tipo_discapacidad            | (ninguno)                              |
      | sub_tipo_discapacidad        | (ninguno)                              |
      | fecha_inicio_discapacidad    |                                        |
      | libreta_militar              |                                        |
      | no_clase                     |                                        |
      | distrito                     |                                        |
      | cabeza_hogar                 | false                                  |
      | grupo_codigo                 | 1                                      |
      | grupo_nombre                 | GRUPO PRINCIPAL                        |
      | observaciones                | Registro creado por automatizacion     |
      | guardar                      | true                                   |
    Entonces deberia visualizar un mensaje de creacion exitosa
