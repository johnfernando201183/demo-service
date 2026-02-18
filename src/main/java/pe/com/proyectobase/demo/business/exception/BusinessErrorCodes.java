package pe.com.proyectobase.demo.business.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static pe.com.proyectobase.demo.business.exception.Constants.*;

/**
 * <b>Class</b>: BusinessErrorCodes <br/>
 * <b>Copyright</b>: 2025 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2025  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Pabel Bautista <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     January 9, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@Getter
@AllArgsConstructor
public enum BusinessErrorCodes {

  DATE_NULL("001", BUSINESS_ERROR, "El campo fechaReferencia requerido"),

  INPUT_CONDITION_REQUERID("004", BUSINESS_ERROR, "No se encontró campo input %s al evaluar las condiciones del flujo"),
  ERR_SERVICE("005", BUSINESS_ERROR, "%s"),
  ERR_SERVICE_TECHNICAL("005-T", TECHNICAL_ERROR, "%s"),
  DB_ERROR("006", TECHNICAL_ERROR, "Error al integrarse con la base de datos: %s"),
  WC_NOT_MAPPING("007", TECHNICAL_ERROR, "Error al encontrar servicio %s, comunicarse por soporte tecnico"),
  WC_ENDOSO_ERROR("008", TECHNICAL_ERROR, "Error al integrarse con el servicio Endoso: %s"),
  WC_ENDOSO_PK_ERROR("009", TECHNICAL_ERROR, "Error al integrarse con el servicio EndosoPK: %s"),

  SYSTEM_CONNECTION_ERROR("SNE-CO-001", TECHNICAL_ERROR, "Error de conexión con la base de datos"),
  SYSTEM_DATABASE_ERROR("SNE-DB-001", TECHNICAL_ERROR, "Error interno del servicio de datos"),
  SYSTEM_PROCESSING_ERROR("SNE-PR-001", TECHNICAL_ERROR, "Error al procesar la solicitud"),
  SYSTEM_INFRASTRUCTURE_ERROR("SNE-IN-001", TECHNICAL_ERROR, "Error en la infraestructura del sistema"),
  SYSTEM_UNEXPECTED_ERROR("SNE-SY-001", TECHNICAL_ERROR, "Error interno no identificado del sistema"),
  NO_CONTENT("", SYSTEM, "Sin Contenido");

  private final String code;
  private final String type;
  private final String description;
}
