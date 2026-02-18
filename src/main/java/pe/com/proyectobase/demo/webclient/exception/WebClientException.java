package pe.com.proyectobase.demo.webclient.exception;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import pe.com.proyectobase.demo.business.exception.ErrorCodeBuilder;
import pe.com.proyectobase.demo.business.exception.ErrorConstant;
import pe.com.proyectobase.demo.business.exception.KunturException;

/**
 * <b>Class</b>:  <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Backend <br/>.
 *
 * @author 2026  Pacifico Seguros - Backend <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: JohnFernando SalazarPardo <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     February 12, 2026 Creación de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
public class WebClientException extends KunturException {

  private static final long serialVersionUID = 1L;

  @Builder
  public WebClientException(HttpStatus httpStatus, String id, String code, String type,
                            ErrorConstant.Category category, String description,
                            String externalDescription, String legacyCode, List<String> errors) {
    super(httpStatus, id, code, type, category, description, externalDescription, legacyCode, errors);
  }

  /**
   * createException.
   * @param: httpStatus
   * @param: description
   * @param: error
   * @return WebClientException
   */
  public static WebClientException createException(HttpStatus httpStatus, WebClientErrorCodes webClientErrorCodes) {
    String code = ErrorCodeBuilder.getErrorCode(
        ErrorConstant.Type.SYSTEM,
        ErrorConstant.Layer.SUPPORT,
        ErrorConstant.SystemComponent.SUPPORT,
        webClientErrorCodes.getCode());

    return WebClientException.builder()
        .httpStatus(httpStatus == null ? HttpStatus.INTERNAL_SERVER_ERROR : httpStatus)
        .id(UUID.randomUUID().toString())
        .code(code)
        .type(ErrorConstant.Type.SYSTEM.getDescription())
        .description(webClientErrorCodes.getDescription())
        .category(ErrorConstant.Category.ERROR)
        .errors(Collections.singletonList(webClientErrorCodes.getTitle()))
        .build();
  }

  /**
   * createException.
   * @param: httpStatus
   * @param: description
   * @param: error
   * @return WebClientException
   */
  public static WebClientException createException(String code, String type,
                                                   HttpStatus httpStatus, WebClientErrorCodes webClientErrorCodes) {
    return WebClientException.builder()
        .httpStatus(httpStatus == null ? HttpStatus.INTERNAL_SERVER_ERROR : httpStatus)
        .id(UUID.randomUUID().toString())
        .code(code)
        .type(type)
        .description(webClientErrorCodes.getDescription())
        .category(ErrorConstant.Category.ERROR)
        .errors(Collections.singletonList(webClientErrorCodes.getTitle()))
        .build();
  }

}
