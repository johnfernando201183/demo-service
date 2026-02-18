package pe.com.proyectobase.demo.util.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import pe.com.proyectobase.demo.business.exception.BusinessException;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuesta;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuestaError;
import pe.com.proyectobase.demo.util.validation.HeaderValidator;
import reactor.core.publisher.Mono;

/**
 * <b>Class</b>: SecurityHeaderFilter <br/>
 * <b>Copyright</b>: 2025 Pacifico Seguros - Backend <br/>.
 *
 * @author 2025  Pacifico Seguros - Backend <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: jquispegpacifico <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     July 14, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@Component
@Order(2)
@RequiredArgsConstructor
@Slf4j
public class SecurityHeaderFilter implements WebFilter {

  private final ObjectMapper objectMapper;

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
    String path = exchange.getRequest().getURI().getPath();

    // No filtrar endpoints de actuator/health
    if (shouldSkipFilter(path)) {
      return chain.filter(exchange);
    }

    try {
      // Extraer headers
      String contentType = exchange.getRequest().getHeaders().getFirst("Content-Type");
      String transactionId = exchange.getRequest().getHeaders().getFirst("Transaccion-Id");
      String applicationId = exchange.getRequest().getHeaders().getFirst("Aplicacion-Id");
      String applicationName = exchange.getRequest().getHeaders().getFirst("Nombre-Aplicacion");
      String consumerUserId = exchange.getRequest().getHeaders().getFirst("Usuario-Consumidor-Id");
      String consumerServiceName = exchange.getRequest().getHeaders().getFirst("Nombre-Servicio-Consumidor");

      log.debug("Validando headers de seguridad para endpoint: [{}]",
                HeaderValidator.sanitizeForLog(path));

      // Validar headers
      HeaderValidator.validateAndSanitizeHeaders(
          contentType,
          transactionId,
          applicationId,
          applicationName,
          consumerUserId,
          consumerServiceName
      );

      log.debug("Headers validados exitosamente para endpoint: [{}]",
                HeaderValidator.sanitizeForLog(path));

      // Si la validación pasa, continuar con la cadena de filtros
      return chain.filter(exchange);

    } catch (BusinessException businessException) {
      log.warn("Error de validación en headers para endpoint [{}]: {}",
               HeaderValidator.sanitizeForLog(path), businessException.getDescription());
      return handleSecurityError(exchange.getResponse(), businessException);
    } catch (Exception e) {
      log.error("Error inesperado en SecurityHeaderFilter para endpoint [{}]: {}",
                HeaderValidator.sanitizeForLog(path), e.getMessage(), e);
      return handleGenericSecurityError(exchange.getResponse());
    }
  }

  private boolean shouldSkipFilter(String path) {
    return path.contains("/actuator")
            || path.contains("/health")
            || path.contains("/metrics");
  }

  private Mono<Void> handleSecurityError(ServerHttpResponse response, BusinessException businessException) {
    try {
      ErrorRespuestaError errorDetail = new ErrorRespuestaError();
      errorDetail.setTipo(ErrorRespuestaError.TipoEnum.FUNCIONAL);
      errorDetail.setCodigo(businessException.getCode());
      errorDetail.setMensaje(businessException.getDescription());

      ErrorRespuesta errorRespuesta = new ErrorRespuesta();
      errorRespuesta.setError(errorDetail);

      return writeErrorResponse(response, HttpStatus.BAD_REQUEST, errorRespuesta);
    } catch (Exception e) {
      log.error("Error al manejar BusinessException en SecurityHeaderFilter: {}", e.getMessage(), e);
      return handleGenericSecurityError(response);
    }
  }

  private Mono<Void> handleGenericSecurityError(ServerHttpResponse response) {
    try {
      ErrorRespuestaError errorDetail = new ErrorRespuestaError();
      errorDetail.setCodigo("SNE-SE-001");
      errorDetail.setMensaje("Error de validación en headers de seguridad");

      ErrorRespuesta errorRespuesta = new ErrorRespuesta();
      errorRespuesta.setError(errorDetail);

      return writeErrorResponse(response, HttpStatus.BAD_REQUEST, errorRespuesta);
    } catch (Exception e) {
      log.error("Error crítico en SecurityHeaderFilter: {}", e.getMessage(), e);
      response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
      return response.setComplete();
    }
  }

  private Mono<Void> writeErrorResponse(ServerHttpResponse response, HttpStatus status, ErrorRespuesta apiError) {
    try {
      response.setStatusCode(status);
      response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

      String errorJson = objectMapper.writeValueAsString(apiError);
      DataBuffer buffer = response.bufferFactory().wrap(errorJson.getBytes());

      return response.writeWith(Mono.just(buffer));
    } catch (Exception e) {
      log.error("Error al escribir respuesta de error en SecurityHeaderFilter: {}", e.getMessage(), e);
      response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
      return response.setComplete();
    }
  }
}
