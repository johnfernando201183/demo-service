package pe.com.proyectobase.demo.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.netty.util.internal.StringUtil;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.util.UriBuilder;
import pe.com.proyectobase.demo.business.exception.BusinessErrorCodes;
import pe.com.proyectobase.demo.business.exception.BusinessException;
import pe.com.proyectobase.demo.model.AuditRequest;
import reactor.core.publisher.Mono;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.security.SecureRandom;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * <b>Class</b>: UtilsFunctions <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2024  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Diego Diaz <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     May 6, 2024 Creacion de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
@UtilityClass
public final class UtilsFunctions {

  private static final SecureRandom random = new SecureRandom();

  /**
   * Obtiene la fecha actual con un formato ingresado.
   *
   * @param formatDateString pattern a aplicar
   * @return string
   */
  public static String toDateString(LocalDate date, String formatDateString) {
    if (date != null) {
      return date.format(DateTimeFormatter.ofPattern(formatDateString));
    }
    return null;
  }

  /**
   * Escribe el json request.
   *
   * @param request objeto a pintar
   * @return string
   */
  public static String toJsonString(Object request) {
    try {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      return mapper.writeValueAsString(request);
    } catch (Exception e) {
      log.error("Error toJsonString: ", e);
      return "";
    }
  }

  /**
   * Metodo que se encarga de generar un estado no content.
   *
   * @return BusinessException.
   */
  public static BusinessException createNoContentException() {
    return BusinessException.createException(HttpStatus.NO_CONTENT, BusinessErrorCodes.NO_CONTENT,
        BusinessErrorCodes.NO_CONTENT.getDescription());
  }

  /**
   * Metodo que se encarga de validar los errores.
   *
   * @param errors lista de errores.
   * @return Mono.
   */
  public static Mono<Void> validateErrors(List<String> errors, BusinessErrorCodes errorCodes) {
    if (!errors.isEmpty()) {
      return Mono.error(BusinessException.createException(HttpStatus.BAD_REQUEST, errorCodes,
          String.join(", ", errors)));
    }
    return Mono.empty();
  }


  /**
   * Metodo que se encarga de validar la fecha.
   *
   * @param date del tipo String.
   * @return LocalDate.
   */
  public static LocalDate toValidLocalDate(String date) {
    return StringUtil.isNullOrEmpty(date) ? LocalDate.now() : LocalDate.parse(date);
  }

  /**
   * Metodo que se encarga de validar si un string es nulo o vacio.
   *
   * @param value del tipo String.
   * @return String.
   */
  public static String validNullEmpty(String value) {
    return StringUtil.isNullOrEmpty(value) ? null : value.trim();
  }

  /**
   * Metodo que se encarga de validar si un string es nulo o vacio.
   *
   * @param value del tipo String.
   * @return LocalDate.
   */
  public static LocalDate validNullEmptyDate(String value, String format) {
    if (StringUtil.isNullOrEmpty(value)) {
      return null;
    } else {
      LocalDateTime dateTime = LocalDateTime.parse(value, DateTimeFormatter.ofPattern(format));
      return dateTime.toLocalDate();
    }
  }

  /**
   * Metodo que se encarga de encontrar el estado civil.
   *
   * @param civilStatus del tipo String.
   * @return String.
   */
  public static String findCivilStatus(String civilStatus) {
    return switch (civilStatus) {
      case "1" -> "S";
      case "2" -> "C";
      case "3" -> "V";
      case "4" -> "D";
      case "5" -> "O";
      case "6" -> "E";
      default -> null;
    };
  }

  /**
   * Metodo que se encarga de encontrar el sexo.
   *
   * @param sex del tipo String.
   * @return String.
   */
  public static String findSex(String sex) {
    return switch (sex) {
      case "1" -> "M";
      case "2" -> "F";
      default -> null;
    };
  }


  /**
   * Genera un código único.
   *
   * @return String
   */
  public static String uniqueCode() {
    return IntStream.range(GlobalConstants.NUMBER_ZERO, 12)
        .mapToObj(i -> String.valueOf(random.nextInt(10)))
        .collect(Collectors.joining());
  }

  /**
   * Metodo que se encarga de convertir una valor double a string con separador de miles.
   *
   * @param value del tipo Double.
   * @return String.
   */
  public static String doubleWithMiles(Double value) {
    NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
    nf.setMinimumFractionDigits(2);
    nf.setMaximumFractionDigits(2);
    return nf.format(value);
  }

  /**
   * Metodo que se encarga de validar si un string es nulo o vacio.
   *
   * @param value del tipo String.
   * @return String.
   */
  public static String validMotorChassis(String value) {
    return StringUtil.isNullOrEmpty(value) ? null : value.toUpperCase();
  }

  /**
   * Completa un número con ceros a la izquierda hasta alcanzar la longitud especificada.
   *
   * @param number el número a completar
   * @param length la longitud deseada
   * @return el número completado con ceros a la izquierda
   */
  public static String numbersCompleteWithZero(String number, int length) {
    int missingChars = length - number.length();
    return missingChars > GlobalConstants.NUMBER_ZERO
        ? GlobalConstants.NUMBER_ZERO.toString().repeat(missingChars) + number : number;
  }

  /**
   * Redondea un valor double a dos decimales.
   *
   * @param value el valor a redondear
   * @return el valor redondeado
   */
  public static Double roundDouble(double value) {
    return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
  }

  /**
   * Agrega un parámetro a la URI si el valor no es nulo ni vacío.
   *
   * @param uriBuilder el UriBuilder donde se agregará el parámetro
   * @param name       el nombre del parámetro
   * @param value      el valor del parámetro
   */
  public static void addParamIsNotEmpty(UriBuilder uriBuilder, String name, String value) {
    if (value != null && !value.trim().isEmpty()) {
      uriBuilder.queryParam(name, value);
    }
  }

  /**
   * Valida si un valor es nulo o vacío, y devuelve una cadena vacía si lo es.
   *
   * @param value el valor a validar
   * @return el valor validado o una cadena vacía si es nulo o vacío
   */
  public static String validEmpty(String value) {
    return StringUtil.isNullOrEmpty(value) ? GlobalConstants.EMPTY_STRING : value.trim();
  }

  /**
   * Convierte un valor de cadena a un número entero, devolviendo null si el valor es nulo o vacío.
   *
   * @param value el valor de cadena a convertir
   * @return el número entero o null si el valor es nulo o vacío
   */
  public static Integer validNumber(String value) {
    return StringUtils.isEmpty(value) ? null : Integer.parseInt(value);
  }

  /**
   * Valida si un valor de fecha es nulo o vacío, y devuelve una fecha por defecto si lo es.
   *
   * @param value el valor de fecha a validar
   * @return la fecha validada o una fecha por defecto si es nula o vacía
   */
  public static String validEmptyAndDefaultDate(String value) {
    return StringUtil.isNullOrEmpty(value) ? GlobalConstants.DEFAULT_DATE : value.trim();
  }

  /**
   * Convierte minutos a formato de horas y minutos legible.
   *
   * @param minutes Los minutos a convertir
   * @return String en formato "X horas Y minutos" (ej: "1 hora 30 minutos")
   */
  public static String convertMinutesToHoursAndMinutes(int minutes) {
    int hours = minutes / 60;
    int remainingMinutes = minutes % 60;
    StringBuilder result = new StringBuilder();
    if (hours > 0) {
      result.append(hours).append(hours == 1 ? " hora" : " horas");
    }
    if (remainingMinutes > 0) {
      if (hours > 0) {
        result.append(" ");
      }
      result.append(remainingMinutes).append(remainingMinutes == 1 ? " minuto" : " minutos");
    }
    if (hours == 0 && remainingMinutes == 0) {
      result.append("0 minutos");
    }
    return result.toString();
  }

  /**
   * This method generates the log when initializing a method.
   *
   * @param input Transaction identifier sent by service consumer.
   * @return Returns a log in String format.
   */
  public static String sanitize(String input) {
    if (input == null) {
      return null;
    }
    return input.replaceAll("[\\r\\n\\t\\f\\\\b]", "_")
            .replaceAll("[^\\p{Print}]", "_");
  }

  /**
   * Sanitizes an object by converting it to string and removing log-forging characters.
   * @param input Object to sanitize.
   * @return Sanitized string representation of the object.
   */
  public static String sanitize(Object input) {
    if (input == null) {
      return null;
    }
    return sanitize(input.toString());
  }

  /**
   * Convert url to base 64 string.
   *
   * @param blobUrl blobUrl
   * @return String
   */
  public static String convertUrlToBase64(String blobUrl) {
    try (InputStream inputStream = new URL(blobUrl).openStream();
         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
      byte[] buffer = new byte[1024];
      int bytesRead;
      while ((bytesRead = inputStream.read(buffer)) != -1) {
        byteArrayOutputStream.write(buffer, 0, bytesRead);
      }
      byte[] urlBytes = byteArrayOutputStream.toByteArray();
      return Base64.getEncoder().encodeToString(urlBytes);
    } catch (Exception e) {
      log.error("Error al intentar convertir la URL a Base64: {}", e.getMessage());
    }
    return "";
  }

  /**
   * Genera las cabeceras para el webClient.
   *
   * @param supported un Map que contiene info para las cabeceras
   * @param audit     AuditRequest
   * @return HttpHeaders
   */
  public static HttpHeaders setHeadersNew(Map<String, String> supported, AuditRequest audit) {
    HttpHeaders headers = new HttpHeaders();
    headers.add(GlobalConstants.TRANSACTION_ID, audit.getTransactionId());
    headers.set(GlobalConstants.APPLICATION_ID, audit.getApplicationId());
    headers.set(GlobalConstants.APPLICATION_NAME, audit.getApplicationName());
    headers.set(GlobalConstants.CONSUMER_USER_ID, audit.getConsumerUserId());
    headers.set(GlobalConstants.CONSUMER_SERVICE_NAME, audit.getConsumerServiceName());
    headers.add(GlobalConstants.SUBSCRIPTION_KEY, supported.get(GlobalConstants.CONFIG_SUBSCRIPTION_KEY));
    headers.add(HttpHeaders.ACCEPT, GlobalConstants.CONTENT_TYPE);
    return headers;
  }

}
