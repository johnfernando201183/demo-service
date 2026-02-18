package pe.com.proyectobase.demo.util;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

/**
 * <b>Class</b>: LoggerUtils <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - Teamsoft <br/>.
 *
 * @author 2024  Pacifico Seguros - Teamsoft <br/>
 * <u>Service Provider</u>: Teamsoft <br/>
 * <u>Developed by</u>: JOR <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     16/07/2024 Creación de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
@UtilityClass
public class LoggerConstants {

  /**
   * Metodo que se encarga de generar el log mostrando los parametros de entrada.
   *
   * @param uuid  campos de auditoria obtenidos desde el header.
   * @param input parametros de entrada.
   */
  public static void printInputJson(String uuid, Object input) {
    String nameClass = Thread.currentThread().getStackTrace()[2].getClassName();
    Integer lineNumber = Thread.currentThread().getStackTrace()[2].getLineNumber();
    log.info("{} : {} - [idTx={}] Datos de entrada => {}", nameClass, lineNumber, uuid, UtilsFunctions.toJsonString(input));
  }

  /**
   * Metodo que se encarga de generar el log mostrando los parametros de entrada.
   *
   * @param uuid   campos de auditoria obtenidos desde el header.
   * @param output parametros de salida.
   */
  public static void printOutputJson(String uuid, Object output) {
    String nameClass = Thread.currentThread().getStackTrace()[2].getClassName();
    Integer lineNumber = Thread.currentThread().getStackTrace()[2].getLineNumber();
    log.info("{} : {} - [idTx={}] Datos de salida => {}", nameClass, lineNumber, uuid, UtilsFunctions.toJsonString(output));
  }

  /**
   * Metodo que se encarga de generar el log mostrando los parametros de entrada.
   *
   * @param uuid  campos de auditoria obtenidos desde el header.
   * @param input parametros de entrada.
   */
  public static void printErrors(String uuid, Object input) {
    String nameClass = Thread.currentThread().getStackTrace()[2].getClassName();
    Integer lineNumber = Thread.currentThread().getStackTrace()[2].getLineNumber();
    log.error("{} : {} - [idTx={}] Error generado => {}", nameClass, lineNumber, uuid, input.toString());
  }


}
