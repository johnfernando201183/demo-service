package pe.com.proyectobase.demo.util.validation;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import pe.com.proyectobase.demo.business.exception.BusinessErrorCodes;
import pe.com.proyectobase.demo.business.exception.BusinessException;
import pe.com.proyectobase.demo.util.Headers;

import java.util.regex.Pattern;

/**
 * <b>Class</b>: HeaderValidator <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2024  Pacifico Seguros - La Chakra
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Pabel Bautista <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     January 9, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@UtilityClass
@Slf4j
public class HeaderValidator {

  private static final Pattern SCRIPT_PATTERN = Pattern.compile(
      "(?i)<\\s*script\\b",
      Pattern.CASE_INSENSITIVE
  );
  private static final Pattern JAVASCRIPT_PATTERN = Pattern.compile(
      "(?i)javascript\\s*:",
      Pattern.CASE_INSENSITIVE
  );
  private static final Pattern EVENT_HANDLER_PATTERN = Pattern.compile(
      "(?i)\\bon(blur|change|click|dblclick|error|focus|keydown|keypress|keyup|load|mousedown"
              + "|mousemove|mouseout|mouseover|mouseup|reset|resize|select|submit)\\s*=",
      Pattern.CASE_INSENSITIVE
  );
  private static final Pattern HTML_TAG_PATTERN = Pattern.compile(
      "<[^>]{1,100}>",
      Pattern.CASE_INSENSITIVE
  );
  private static final Pattern HTML_CHARS_PATTERN = Pattern.compile(
      "[<>\"'`]"
  );
  private static final Pattern DANGEROUS_CHARS_PATTERN = Pattern.compile(
      "[\\x00-\\x1F\\x7F]"
  );
  private static final Pattern ID_PATTERN = Pattern.compile("^[a-zA-Z0-9\\-_]{1,50}$");
  private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z0-9\\s\\-_.]{1,100}$");
  private static final Pattern UUID_PATTERN = Pattern.compile(
      "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$"
  );

  /**
   * Valida y sanitiza todos los headers de la request.
   *
   * @throws BusinessException si algún header contiene valores inválidos o patrones XSS
   */
  public static void validateAndSanitizeHeaders(
      String contentType,
      String transactionId,
      String applicationId,
      String applicationName,
      String consumerUserId,
      String consumerServiceName) throws BusinessException {

    log.debug("Validando headers de seguridad");
    if (StringUtils.hasText(contentType)) {
      validateContentType(contentType);
    }
    if (StringUtils.hasText(transactionId)) {
      validateTransactionId(transactionId);
    }
    if (StringUtils.hasText(applicationId)) {
      validateApplicationId(applicationId);
    }
    if (StringUtils.hasText(applicationName)) {
      validateApplicationName(applicationName);
    }
    if (StringUtils.hasText(consumerUserId)) {
      validateConsumerUserId(consumerUserId);
    }
    if (StringUtils.hasText(consumerServiceName)) {
      validateConsumerServiceName(consumerServiceName);
    }
    log.debug("Validación de headers completada exitosamente");
  }

  /**
   * Valida el Content-Type (debe ser application/json).
   * @param contentType el Content-Type a validar
   * @throws BusinessException si el Content-Type es inválido
   */
  private static void validateContentType(String contentType) throws BusinessException {
    if (!Headers.CONTENT_TYPE_VALUE.equalsIgnoreCase(contentType.trim())) {
      log.warn("Content-Type inválido: {}", sanitizeForLog(contentType));
      throw BusinessException.createException(
              HttpStatus.BAD_REQUEST,
              BusinessErrorCodes.ERR_SERVICE,
              "Header Content-Type debe ser 'application/json'"
      );
    }
  }


  /**
   * Valida el Transaction-Id (debe ser UUID válido).
   */
  private static void validateTransactionId(String transactionId) throws BusinessException {
    if (containsXssPatterns(transactionId)) {
      log.warn("Transaction-Id contiene patrones XSS: {}", sanitizeForLog(transactionId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Transaction-Id contiene caracteres no válidos"
      );
    }

    if (!UUID_PATTERN.matcher(transactionId).matches()) {
      log.warn("Transaction-Id no tiene formato UUID válido: {}", sanitizeForLog(transactionId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Transaction-Id debe tener formato UUID válido"
      );
    }
  }

  /**
   * Valida el Application-Id.
   */
  private static void validateApplicationId(String applicationId) throws BusinessException {
    if (containsXssPatterns(applicationId)) {
      log.warn("Application-Id contiene patrones XSS: {}", sanitizeForLog(applicationId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Application-Id contiene caracteres no válidos"
      );
    }

    if (!ID_PATTERN.matcher(applicationId).matches()) {
      log.warn("Application-Id no válido: {}", sanitizeForLog(applicationId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Application-Id solo puede contener letras, números, guiones y guiones bajos"
      );
    }
  }

  /**
   * Valida el nombre de aplicación.
   */
  private static void validateApplicationName(String applicationName) throws BusinessException {
    if (containsXssPatterns(applicationName)) {
      log.warn("Nombre-Aplicacion contiene patrones XSS: {}", sanitizeForLog(applicationName));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Nombre-Aplicacion contiene caracteres no válidos"
      );
    }

    if (!NAME_PATTERN.matcher(applicationName).matches()) {
      log.warn("Nombre-Aplicacion no válido: {}", sanitizeForLog(applicationName));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Nombre-Aplicacion contiene caracteres no permitidos"
      );
    }
  }

  /**
   * Valida el Usuario-Consumidor-Id.
   */
  private static void validateConsumerUserId(String consumerUserId) throws BusinessException {
    if (containsXssPatterns(consumerUserId)) {
      log.warn("Usuario-Consumidor-Id contiene patrones XSS: {}", sanitizeForLog(consumerUserId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Usuario-Consumidor-Id contiene caracteres no válidos"
      );
    }

    if (!ID_PATTERN.matcher(consumerUserId).matches()) {
      log.warn("Usuario-Consumidor-Id no válido: {}", sanitizeForLog(consumerUserId));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Usuario-Consumidor-Id solo puede contener letras, números, guiones y guiones bajos"
      );
    }
  }

  /**
   * Valida el nombre del servicio consumidor.
   */
  private static void validateConsumerServiceName(String consumerServiceName) throws BusinessException {
    if (containsXssPatterns(consumerServiceName)) {
      log.warn("Nombre-Servicio-Consumidor contiene patrones XSS: {}", sanitizeForLog(consumerServiceName));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Nombre-Servicio-Consumidor contiene caracteres no válidos"
      );
    }

    if (!NAME_PATTERN.matcher(consumerServiceName).matches()) {
      log.warn("Nombre-Servicio-Consumidor no válido: {}", sanitizeForLog(consumerServiceName));
      throw BusinessException.createException(
          HttpStatus.BAD_REQUEST,
          BusinessErrorCodes.ERR_SERVICE,
          "Nombre-Servicio-Consumidor contiene caracteres no permitidos"
      );
    }
  }

  /**
   * Detecta patrones XSS en el texto.
   */
  private static boolean containsXssPatterns(String input) {
    if (!StringUtils.hasText(input)) {
      return false;
    }
    return SCRIPT_PATTERN.matcher(input).find()
        || JAVASCRIPT_PATTERN.matcher(input).find()
        || EVENT_HANDLER_PATTERN.matcher(input).find()
        || HTML_TAG_PATTERN.matcher(input).find()
        || HTML_CHARS_PATTERN.matcher(input).find()
        || DANGEROUS_CHARS_PATTERN.matcher(input).find();
  }

  /**
   * Sanitiza texto para logging seguro previniendo Log Injection.
   * Este método garantiza que el output es completamente seguro para logs.
   */
  public static String sanitizeForLog(String input) {
    if (input == null) {
      return "null";
    }

    if (input.trim().isEmpty()) {
      return "EMPTY";
    }
    StringBuilder sb = new StringBuilder();
    for (char c : input.toCharArray()) {
      processCharacter(c, sb);
      if (sb.length() > 197) {
        sb.setLength(197);
        sb.append("...");
        break;
      }
    }

    return sb.toString();
  }

  /**
   * Procesa un carácter individual y lo añade al StringBuilder de forma segura.
   */
  private static void processCharacter(char c, StringBuilder sb) {
    if (c == '\r' || c == '\n') {
      sb.append("_NEWLINE_");
    } else if (c == '\t') {
      sb.append("_TAB_");
    } else if (isControlCharacter(c)) {
      sb.append("_CTRL_");
    } else if (isSpecialCharacterToEscape(c)) {
      appendEscapedCharacter(c, sb);
    } else if (c >= 32 && c <= 126) {
      sb.append(c);
    } else {
      sb.append("_U").append(String.format("%04X", (int) c)).append("_");
    }
  }

  /**
   * Verifica si un carácter es un carácter de control.
   */
  private static boolean isControlCharacter(char c) {
    return c < 32 || c == 127 || (c >= 128 && c <= 159);
  }

  /**
   * Verifica si un carácter especial necesita ser escapado.
   */
  private static boolean isSpecialCharacterToEscape(char c) {
    return c == '\\' || c == '$' || c == '%' || c == '{' || c == '}' || c == '"' || c == '\'';
  }

  /**
   * Añade un carácter especial escapado al StringBuilder.
   */
  private static void appendEscapedCharacter(char c, StringBuilder sb) {
    switch (c) {
      case '\\':
        sb.append("\\\\");
        break;
      case '$':
        sb.append("\\$");
        break;
      case '%':
        sb.append("\\%");
        break;
      case '{':
        sb.append("\\{");
        break;
      case '}':
        sb.append("\\}");
        break;
      case '"':
        sb.append("\\\"");
        break;
      case '\'':
        sb.append("\\'");
        break;
      default:
        sb.append(c);
        break;
    }
  }

  /**
   * Escapa HTML entities para prevenir XSS.
   */
  public static String escapeHtml(String input) {
    if (!StringUtils.hasText(input)) {
      return input;
    }

    return input
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&#x27;")
        .replace("/", "&#x2F;");
  }
}
