package pe.com.proyectobase.demo.util;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * <b>Class</b>: Headers <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Soaint <br/>.
 *
 * @author 2026  Pacifico Seguros - Soaint <br/>
 * <u>Service Provider</u>: Soaint <br/>
 * <u>Developed by</u>: John Salazar <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     16/02/2026 Creación de Clase.
 *   </li>
 * </ul>
 */
@Component
public class Headers {

  public static final String CONTENT_TYPE_VALUE = "application/json";
  public static final String TRANSACTION_ID = "Transaccion-Id";
  public static final String APPLICATION_ID = "Aplicacion-Id";
  public static final String APPLICATION_NAME = "Nombre-Aplicacion";
  public static final String CONSUMER_USER_ID = "Usuario-Consumidor-Id";
  public static final String CONSUMER_SERVICE_NAME = "Nombre-Servicio-Consumidor";
  public static final String OCP_API_SUBSCRIPTION_KEY = "Ocp-Apim-Subscription-Key";

  private Map<String, String> headerMap = new HashMap<>();

  private void setHeader(String header, Map<String, String> httpHeaders) {
    String headerValue = getHeaderValue(header, httpHeaders);
    headerMap.put(header, headerValue);
  }

  private String getHeaderValue(String header, Map<String, String> httpHeaders) {
    // Buscar primero con el nombre exacto
    String value = httpHeaders.get(header);
    if (value != null) {
      return value;
    }

    // Si no se encuentra, buscar en minúsculas
    String lowerCaseValue = httpHeaders.get(header.toLowerCase());
    if (lowerCaseValue != null) {
      return lowerCaseValue;
    }

    // Si no se encuentra ninguno, devolver cadena vacía
    return "";
  }

  public String get(String key) {
    String value = headerMap.get(key);
    return value != null ? value : "";
  }

  public Map<String, String> getHeaders() {
    return headerMap;
  }

  /**
   * This method is used to set the headers map.
   */
  public void setHeaders(Map<String, String> httpHeaders) {
    setHeader(TRANSACTION_ID, httpHeaders);
    setHeader(APPLICATION_ID, httpHeaders);
    setHeader(APPLICATION_NAME, httpHeaders);
    setHeader(CONSUMER_USER_ID, httpHeaders);
    setHeader(CONSUMER_SERVICE_NAME, httpHeaders);
  }

}
