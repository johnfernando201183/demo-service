package pe.com.proyectobase.demo.advice;

import org.springframework.web.reactive.resource.NoResourceFoundException;
import pe.com.proyectobase.demo.business.exception.ErrorConstant;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.codec.DecodingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebInputException;
import pe.com.proyectobase.demo.business.exception.BusinessException;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuesta;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuestaError;

import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;

import static pe.com.proyectobase.demo.business.exception.ErrorCodeBuilder.getErrorCode;
import static pe.com.proyectobase.demo.business.exception.Constants.TECHNICAL_ERROR;

/**
 * <b>Class</b>: ExposeControllerAdvice <br/>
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
@RestControllerAdvice
@Slf4j
public class GenericExceptionHandler {

  /**
   * This method is used to get only one ErrorResponse.
   *
   * @param exception This is the first paramter to method.
   * @return one ErrorResponse.
   */
  @ExceptionHandler(value = {BusinessException.class})
  public ResponseEntity<ErrorRespuesta> handleBusinessException(BusinessException exception) {
    log.error("=== ExposeControllerAdvice capturó BusinessException ===");
    log.error("Exception type: {}", exception.getType());
    log.error("Exception code: {}", exception.getCode());
    log.error("Exception description: {}", exception.getDescription());


    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(exception.getType().equalsIgnoreCase(TECHNICAL_ERROR)
        ? ErrorRespuestaError.TipoEnum.SISTEMA : ErrorRespuestaError.TipoEnum.FUNCIONAL);
    errorRespuestaError.codigo(exception.getCode());
    errorRespuestaError.mensaje(exception.getDescription());
    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    HttpStatus status = exception.getHttpStatus() != null
        ? exception.getHttpStatus()
        : HttpStatus.BAD_REQUEST;

    log.error("Returning ErrorRespuesta with status {}: {}", status, errorRespuesta);
    return ResponseEntity.status(status).body(errorRespuesta);
  }

  /**
   * Maneja excepciones cuando el Circuit Breaker está abierto.
   * Retorna 400 Bad Request indicando que el servicio no está disponible temporalmente.
   *
   * @param exception CallNotPermittedException del Circuit Breaker
   * @return ResponseEntity con error 400
   */
  @ExceptionHandler(value = {CallNotPermittedException.class})
  public ResponseEntity<ErrorRespuesta> handleCircuitBreakerException(CallNotPermittedException exception) {
    log.error("=== Circuit Breaker está ABIERTO - Servicio no disponible ===");
    log.error("Exception message: {}", exception.getMessage());

    String code = getErrorCode(
        ErrorConstant.Type.FUNCTIONAL,
        ErrorConstant.Layer.SUPPORT,
        ErrorConstant.FunctionalComponent.FORMAT,
        ErrorConstant.Detail.GENERIC_ERROR.getCode());

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.SISTEMA);
    errorRespuestaError.codigo(code);
    errorRespuestaError.mensaje("El servicio no está disponible temporalmente. Por favor, intente nuevamente más tarde.");

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    log.error("Returning Circuit Breaker ErrorRespuesta with status 400: {}", errorRespuesta);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorRespuesta);
  }

  /**
   * This method is used to get only one ErrorModel.
   * @param exception This is the first parameter to method.
   * @return one ErrorModel.
   */
  @ExceptionHandler(value = {ServerWebInputException.class})
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorRespuesta handleWebInputException(ServerWebInputException exception) {
    log.error("Error in input: ", exception);
    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
    String code = getErrorCode(
            ErrorConstant.Type.FUNCTIONAL,
            ErrorConstant.Layer.SUPPORT,
            ErrorConstant.FunctionalComponent.FORMAT,
            ErrorConstant.Detail.GENERIC_ERROR.getCode());
    errorRespuestaError.codigo(code);

    Throwable cause = exception.getCause();

    if (cause instanceof DecodingException) {
      String originalMessage = cause.getLocalizedMessage();
      String translatedMessage = TRANSLATIONS.entrySet().stream()
              .reduce(
                      originalMessage,
                      (msg, entry) -> msg.replace(entry.getKey(), entry.getValue()),
                      (msg1, msg2) -> msg1
              );
      errorRespuestaError.mensaje(translatedMessage);
    } else {
      errorRespuestaError.mensaje(String.format(ErrorConstant.Detail.GENERIC_ERROR.getDescription(),
              Optional.ofNullable(exception.getReason()).orElse("").split(":")[0]));
    }

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);
    return errorRespuesta;
  }

  /**
   * Maneja errores de validación de Spring (@Valid).
   */
  @ExceptionHandler(value = {MethodArgumentNotValidException.class})
  public ErrorRespuesta handleValidationException(MethodArgumentNotValidException exception) {
    log.error("=== ExposeControllerAdvice capturó MethodArgumentNotValidException ===");
    log.error("Validation error: {}", exception.getMessage());

    String errorMessage = exception.getBindingResult()
        .getFieldErrors()
        .stream()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .findFirst()
        .orElse("Error de validación en los datos de entrada");

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
    errorRespuestaError.codigo("005");
    errorRespuestaError.mensaje(errorMessage);

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    log.error("Returning validation ErrorRespuesta: {}", errorRespuesta);
    return errorRespuesta;
  }

  /**
   * Maneja errores de constraint violations.
   */
  @ExceptionHandler(value = {ConstraintViolationException.class})
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorRespuesta handleConstraintViolationException(ConstraintViolationException exception) {
    log.error("error de validación de campos: ", exception);
    String code = getErrorCode(
            ErrorConstant.Type.FUNCTIONAL,
            ErrorConstant.Layer.SUPPORT,
            ErrorConstant.FunctionalComponent.FORMAT,
            ErrorConstant.Detail.GENERIC_ERROR.getCode());

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
    errorRespuestaError.codigo(code);
    errorRespuestaError.mensaje(String.format(ErrorConstant.Detail.GENERIC_ERROR.getDescription(), "incumplimiento de restricciones"));

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    return errorRespuesta;
  }

  private static final Map<String, String> TRANSLATIONS = Map.of(
          "Validation failure", "Validación fallida",
          "must not be null", "no debe ser nulo",
          "must not be blank", "no debe estar vacío",
          "must match", "debe coincidir con",
          "is not present", "no está presente",
          "Required header", "Header requerido",
          "Required parameter", "Parámetro requerido",
          "Value", "Valor",
          "expected pattern", "patrón esperado",
          "JSON decoding error", "Error al decodificar JSON"
  );

  /**
   * Maneja errores de validación de Spring WebFlux (@Valid).
   */
  /**
   * This method is used to get only one ErrorRespuesta.
   * @param exception This is the first paramter to method.
   * @return one ErrorRespuesta.
   */
  @ExceptionHandler(value = {WebExchangeBindException.class})
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorRespuesta handleWebExchangeBindException(WebExchangeBindException exception) {
    log.error("Validation error: required fields are missing or invalid in the request.", exception);
    String code = getErrorCode(
            ErrorConstant.Type.FUNCTIONAL,
            ErrorConstant.Layer.GENERIC,
            ErrorConstant.FunctionalComponent.VALIDATION,
            ErrorConstant.Detail.GENERIC_ERROR.getCode());

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
    errorRespuestaError.codigo(code);

    StringBuilder message = new StringBuilder();
    String reason = Optional.ofNullable(TRANSLATIONS.get(exception.getReason()))
            .orElse(exception.getReason());
    message.append(reason).append(" - ");
    StringJoiner joiner = new StringJoiner(", ");
    exception.getFieldErrors().forEach(fieldError ->
            joiner.add(String.format("%s: %s", fieldError.getField(), fieldError.getDefaultMessage()))
    );
    message.append(joiner);
    errorRespuestaError.mensaje(message.toString());

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    return errorRespuesta;
  }

  /**
   * Handler general para capturar todas las excepciones no manejadas.
   * @param exception La excepción capturada
   * @return ErrorRespuesta
   */
  @ExceptionHandler(value = {Exception.class})
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ErrorRespuesta handleGenericException(Exception exception) {
    log.error("=== ExposeControllerAdvice capturó Exception genérica ===");
    log.error("Exception type: {}", exception.getClass().getSimpleName());
    log.error("Exception message: {}", exception.getMessage());
    log.error("Stack trace: ", exception);

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
    errorRespuestaError.codigo(ErrorConstant.Detail.GENERIC_ERROR.getCode());
    errorRespuestaError.mensaje(String.format(ErrorConstant.Detail.GENERIC_ERROR.getDescription(), exception.getMessage()));

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    log.error("Returning generic ErrorRespuesta: {}", errorRespuesta);
    return errorRespuesta;
  }

  /**
   * Handler general para capturar todas las excepciones no manejadas.
   * @param exception La excepción capturada
   * @return ErrorRespuesta
   */
  @ExceptionHandler(value = {NoResourceFoundException.class})
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorRespuesta handleGenericException(NoResourceFoundException exception) {
    log.error("=== ExposeControllerAdvice capturó Exception genérica ===");
    log.error("Exception type: {}", exception.getClass().getSimpleName());
    log.error("Exception message: {}", exception.getMessage());
    log.error("Stack trace: ", exception);

    ErrorRespuestaError errorRespuestaError = new ErrorRespuestaError();
    errorRespuestaError.tipo(ErrorRespuestaError.TipoEnum.SISTEMA);
    errorRespuestaError.codigo(ErrorConstant.Detail.GENERIC_ERROR.getCode());
    errorRespuestaError.mensaje(String.format(ErrorConstant.Detail.GENERIC_ERROR.getDescription(), "Url no encontrada"));

    ErrorRespuesta errorRespuesta = new ErrorRespuesta();
    errorRespuesta.error(errorRespuestaError);

    log.error("Returning generic ErrorRespuesta: {}", errorRespuesta);
    return errorRespuesta;
  }

}
